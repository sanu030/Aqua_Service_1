package com.abm.mainet.water.rest.ui.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.context.annotation.Primary;

import com.abm.mainet.common.constant.MainetConstants;
import com.abm.mainet.common.integration.dto.DocumentDetailsVO;
import com.abm.mainet.common.integration.dto.WSRequestDTO;

@Primary @RestController
@RequestMapping("/documentUpload")
public class DocumentUploadRestController {

    @RequestMapping(value = "/fileUpload", method = RequestMethod.POST, produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.ALL_VALUE)
    @ResponseStatus(value = HttpStatus.OK)
    @ResponseBody
    public Object fileUpload(
            @RequestBody final WSRequestDTO requestDTO,
            final HttpServletRequest request, final BindingResult bindingResult) {
        List<DocumentDetailsVO> object = castRequestToDataModels(requestDTO, DocumentDetailsVO.class);
        for (DocumentDetailsVO model : object) {
            saveFile(model);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    public static List<DocumentDetailsVO> castRequestToDataModels(WSRequestDTO request, Class<?> clazz) {
        DocumentDetailsVO dataModel = null;
        LinkedHashMap<Long, Object> requestMap = null;
        List<DocumentDetailsVO> dataModelList = new ArrayList<>();
        try {
            List<?> list = (List<?>) request.getDataModel();
            for (Object object : list) {
                requestMap = (LinkedHashMap<Long, Object>) object;
                String jsonString = new JSONObject(requestMap).toString();
                dataModel = (DocumentDetailsVO) new ObjectMapper().readValue(jsonString,
                        clazz);
                dataModelList.add(dataModel);
            }
        } catch (IOException e) {
        }
        return dataModelList;
    }

    public boolean saveFile(final DocumentDetailsVO ddVO) {
        final Base64 base64 = new Base64();
        final String completeDirpath = "D:\\filenet\\1\\test\\";
        final String completPath = completeDirpath + MainetConstants.FILE_PATH_SEPARATOR + ddVO.getDocumentName();
        //FileOutputStream fileOutputStream = null;
        try {
            final File files = new File(completeDirpath);
            if (!files.exists()) {
                if (files.mkdirs()) {
                } else {
                }
            }
            try(FileOutputStream fileOutputStream = new FileOutputStream(completPath)){
            if (ddVO.getDocumentByteCode() != null) {
                fileOutputStream.write(base64.decode(ddVO.getDocumentByteCode()));
                fileOutputStream.flush();
                return true;
            }
            }catch(Exception e) {
            	e.printStackTrace();
            }finally {
            	
            }
            return false;
        } catch (final Exception e1) {
            return false;
        } finally {
            //IOUtils.closeQuietly(fileOutputStream);
        	
        }
    }
}
