package com.abm.mainet.water.scheduler;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.utility.ApplicationSession;
import com.abm.mainet.quartz.domain.QuartzSchedulerMaster;
import com.abm.mainet.water.domain.DBDMeterInfoEntity;
import com.abm.mainet.water.repository.DBDMeterInfoRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author Rohan.Tawade
 */

@Primary
@Service
public class DBDMeterInformation {

	private static final Logger LOGGER = Logger.getLogger(DBDMeterInformation.class);

	@Autowired
	DBDMeterInfoRepository dbdMeterInfoRepo;

	@Transactional
	public void dbdMeterInformation(QuartzSchedulerMaster runtimeBean, List<Object> parameterList) {

		LOGGER.info("Scheduler for dbdMeterInformation started...");

		final String url = ApplicationSession.getInstance().getMessage("dbd.meterinfo.url");
		// "https://dbdiot.com:9292/INTEGRATION-SERVICE/integration/Allmeters/MCGM/rawData/Connector"

		final List<String> ccnNumbers = Arrays.asList(ApplicationSession.getInstance().getMessage("dbd.meterInformation.ccnList").split(","));

		String currentDate = new SimpleDateFormat(MainetConstants.REQUIRED_PG_PARAM.DATEFORMAT_DDMMYYYY).format(new Date());

		ccnNumbers.forEach(ccn -> {
			try {
				Map<String, String> requestMap = new HashMap<>();
				requestMap.put("ccnNo", ccn);
				requestMap.put("date", currentDate);

				HttpHeaders headers = new HttpHeaders();
				headers.add("Content-Type", "application/json");

				HttpEntity<String> requestEntity = null;
				ObjectMapper mapper = new ObjectMapper();
				String jsonRequest = mapper.writeValueAsString(requestMap);
				LOGGER.info("requestEntity before request" + jsonRequest);

				requestEntity = new HttpEntity<>(jsonRequest, headers);
				LOGGER.info("requestEntity before request" + mapper.writeValueAsString(requestEntity));

				RestTemplate restTemplate = new RestTemplate();

				ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.POST, requestEntity, String.class);
				LOGGER.info("DBD Meter Information Body ---------------->" + response.getBody());

				if ((response != null) && (response.getStatusCode() == HttpStatus.OK)) {
					try {
						DBDMeterInfoEntity meterData = mapper.readValue(response.getBody(), DBDMeterInfoEntity.class);
						if (meterData != null) {
							meterData.setResponseBody(response.getBody().toString());
							dbdMeterInfoRepo.save(meterData);
						}
					} catch (Exception ex) {
						LOGGER.error("Error Failed to parse response for CCN: " + ccn, ex);
					}
				} else {
					nonOkResponse(response, ccn);
				}

			} catch (Exception e) {
				LOGGER.info("Exception while Fetching DBD Data ------------->" + e);
				e.printStackTrace();
			}
		});
		LOGGER.info("Scheduler for dbdMeterInformation ended...");
	}

	private void nonOkResponse(ResponseEntity<String> response, String ccn) {
		try {
			LOGGER.error("Non-Ok response for CCN: " + ccn + ": " + response.getStatusCode() + " " + response.getBody());
			ObjectMapper mapper = new ObjectMapper();
			JsonNode root = mapper.readTree(response.getBody());
			if (root.has("errorMessage")) {
				String errorMsg = root.get("errorMessage").asText();
				DBDMeterInfoEntity entity = new DBDMeterInfoEntity();
				entity.setCcnNo(ccn);
				entity.setDate(new Date());
				entity.setStatusCode(response.getStatusCode().toString());
				entity.setErrorMessage(errorMsg);
				entity.setResponseBody(root.toString());
				dbdMeterInfoRepo.save(entity);
			}
		} catch (Exception ex) {
			LOGGER.error("Error while processing non-OK response for CCN: " + ccn, ex);
		}
	}
}
