<!-- Start JSP Necessary Tags -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>


<ul class="nav nav-tabs margin-bottom-10" id="myTab">

	<c:choose>
		<c:when test="${command.mbMasDto.workMbNo eq null }">
			<li id="tab1"><a  href="#menu1" onclick="">Header</a></li>
			<li id="tab2"><a  href="#menu2" onclick=''>MB
					Details</a></li>
			<li id="tab3"><a  href="#menu3" onclick=''>MB
					Non-SOR Items Details</a></li>		
			<!-- <li id="tab4"><a  href="#menu4" onclick=''>MB
					Tax Details</a></li> -->
			<li id="tab4"><a  href="#menu4" onclick="">Enclosures</a></li>
		</c:when>
		<c:otherwise>
			<li id="tab1"><a data-toggle="tab" href="#menu1"
				onclick="openMbMasForm();">Header</a></li>
			<li id="tab2"><a data-toggle="tab" href="#menu2"
				onclick='measurementSheet();'>MB Details</a></li>
			<li id="tab3"><a data-toggle="tab" href="#menu3" onclick='openMbNonSorForm();'>MB
					Non-SOR Items Details</a></li>		
			<!-- <li id="tab4"><a data-toggle="tab" href="#menu4"
				onclick='openMbTaxDetailsForm()'>MB Tax Details</a></li> -->
			<li id="tab4"><a data-toggle="tab" href="#menu4"
				onclick="openAddMbEnclosuersForm();">Enclosures</a></li>
		</c:otherwise>
	</c:choose>
</ul>
