<%@tag import="com.abm.mainet.common.exception.FrameworkException"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<%@ attribute name="url" required="true" rtexprvalue="true" type="java.lang.String" description="url of the helpdoc"%>


<div class="additional-btn">
                <c:if test="${command.commonHelpDoc.filePath ne null and (not empty command.commonHelpDoc.filePath) }">
					<a href="${URL}?ShowHelpDoc" target="_new" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"><span class="hide">Help</span></i></a>

				</c:if>
				<c:if test="${command.commonHelpDoc.filePath eq null}">
					<a onclick="helpDocMsg();" href="javascript:void(0);" data-toggle="tooltip" data-original-title="Help"><i
						class="fa fa-question-circle fa-lg"><span class="hide">Help</span></i></a>
				</c:if>
</div>