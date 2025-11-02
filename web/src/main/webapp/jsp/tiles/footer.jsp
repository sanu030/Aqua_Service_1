<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="now" class="java.util.Date" />
<fmt:formatDate var="year" value="${now}" pattern="YYYY" />
<!-- Footer Start -->
    <footer class="clearfix">
     <%--  <div class="social-icons pull-left">
        <ul>
          <li class="twitter"><a href="<spring:message text="https://twitter.com/" code="eip.Twitter"/>" title="Twitter" target="_blank">Twitter</a></li>
          <li class="facebook"><a href="<spring:message text="https://www.facebook.com/" code="eip.Facebook"/>" title="Facebook"  target="_blank">Facebook</a></li>
          <li class="youtube"><a href="<spring:message text="https://www.youtube.com/" code="eip.youtube"/>" title="Youtube"  target="_blank">YouTube</a></li>
        </ul>
      </div> --%>
      <div class="footer-links pull-right"> 
		  <a title="Privacy Policy" class="fancybox fancybox.ajax" target="_self" href="./jsp/tiles/PrivacyPolicy.jsp"><spring:message text="Privacy Policy" code="eip.Privacy" /></a> 
		  <a title="Terms &amp; Conditions" class="fancybox fancybox.ajax" target="_self" href="./jsp/tiles/TermsCondition.jsp"><spring:message text="Terms &amp; Conditions" code="eip.Terms" /></a> 
		  <a title="Refund / Cancellation" class="fancybox fancybox.ajax" target="_self" href="./jsp/tiles/RefundCancellation.jsp"><spring:message text="Refund / Cancellation" code="eip.Refund" /></a> 
		  <a title="Copyright &copy; ABM" href="http://abmindia.com/" target="_new"><spring:message text="Copyright &copy; ABM" code="eip.copyright" /> ${year}</a>
	  </div>
      </footer>
<!-- Footer End -->