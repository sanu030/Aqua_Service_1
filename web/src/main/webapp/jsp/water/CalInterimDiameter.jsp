<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="apptags" tagdir="/WEB-INF/tags"%>




<h4>Calculation for length of pipe for internal diameter</h4>
								<section id="section1">
									<div class="panel-group accordion-toggle" id="accordion_single_collapse">
										<div  class="panel panel-default">
											<div class="panel-heading">
												<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#CDC">Connection Design Calculation</a></h4>
											</div>
											<div id="CDC" class="panel-collapse collapse in">
												<div class="panel-body">
													<table class="table table-bordered">
														<thead>
															<tr>
																<th colspan="3" class="text-center">Connection Design Calculation</th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-4 control-label">Pressure in PSI</label>
																		<div class="col-sm-4">
																			<form:input path="processFourDTO.design.pressureInPsi" class="form-control text-center hasDecimal" id="pressureInPsi" onchange="calculateHf()" disabled="${command.viewMode eq 'Y' ? true : false }"/>
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-4 control-label">Head Loss in feet</label>
																		<div class="col-sm-4">
																			<form:input path="processFourDTO.design.headLossInFeet" class="form-control text-center hasDecimalWithNegative" id="headLossInFeet" onchange="calculateHf()" disabled="${command.viewMode eq 'Y' ? true : false }"/>
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-4 control-label">Hf in mts</label>
																		<div class="col-sm-4">
																		<form:input path="processFourDTO.design.hfInMts" class="form-control text-center hasDecimal" id="hfInMts" readonly="true"/>
																		</div>
																	</div>
																</td>
															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</section>
								<section id="section2">
									<div class="panel-group accordion-toggle" id="accordion_single_collapse">
										<div  class="panel panel-default">
											<div class="panel-heading">
												<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#CRR">Connection Ready Reckoner</a></h4>
											</div>
											<div id="CRR" class="panel-collapse collapse in">
												<div class="panel-body">
													<table class="table table-bordered">
														<thead>
															<tr>
																<th colspan="2" class="text-center">Connection Ready Reckoner</th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-3 control-label">Supply in HRS</label>
																		<div class="col-sm-4">
																			<form:input path="processFourDTO.design.supplyHrs" class="form-control text-center hasDecimal" id="supplyHrs" onchange="calculateDiameter()" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"/>
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-3 control-label">Length in Meters</label>
																		<div class="col-sm-4">
																	<form:input path="processFourDTO.design.totalPipeLength" class="form-control text-center hasDecimal" id="totalPipeLength" onchange="calculateDiameter()" maxlength="10" disabled="${command.viewMode eq 'Y' ? true : false }"/>
																		</div>
																	</div>
																</td>
															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</section>
								<section id="section3">
									<div class="panel-group accordion-toggle" id="accordion_single_collapse">
										<div  class="panel panel-default">
											<div class="panel-heading">
												<h4 type="h4" class="panel-title table" id=""><a data-toggle="collapse" data-parent="#accordion_single_collapse" href="#DMC">Dia Meter Calculation</a></h4>
											</div>
											<div id="DMC" class="panel-collapse collapse in">
												<div class="panel-body">
													<table class="table table-bordered">
														<thead>
															<tr>
																<th colspan="3" class="text-center">Dia Meter Calculation</th>
															</tr>
														</thead>
														<tbody>
															<tr>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">Dia Meter</label>
																		<div class="col-sm-4">
																			<form:input path="processFourDTO.design.diaMeter" class="form-control text-center hasDecimal" id="diaMeter" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">Suggested Size of Connection</label>
																		<div class="col-sm-4">
																	<form:input path="processFourDTO.design.suggSizeOfConn" class="form-control text-center" id="suggSizeOfConn" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">DC</label>
																		<div class="col-sm-4">
																			<form:input path="processFourDTO.design.connDc" class="form-control text-center" id="connDc" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
															</tr>
															<tr>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">Size Of Connection</label>
																		<div class="col-sm-4">
																			<form:input path="" class="form-control text-center" id="szConn" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">Size Of Internal Line</label>
																		<div class="col-sm-4">
																	<form:input path="" class="form-control text-center" id="szInternalLine" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
																<td>
																	<div class="form-group margin-bottom-0">
																		<label for="" class="col-sm-5 control-label">Size Of Meter</label>
																		<div class="col-sm-4">
																			<form:input path="" class="form-control text-center" id="szMeter" readonly="true" maxlength="10" />
																		</div>
																	</div>
																</td>
															</tr>
														</tbody>
													</table>
												</div>
											</div>
										</div>
									</div>
								</section>
						
										
											
															
											
									