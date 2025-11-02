<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<script async src="//bmcapmdgsvr1-2.mcgm.gov.in/nv/netvision/nv_bootstrap.js" type="text/javascript"> </script>
<%
	String getURL = request.getServletPath().toString();
	System.out.println(getURL);
%>
<script type="text/javascript">
	function changeLanguage(url) {
		var array = document.URL.split('/');
		array = array[array.length - 1];
		url = url + '&url=' + array;
		window.location.href = url;
	}
</script>
<div class="topbar">
	<div class="topbar-left">
		<div class="logo">
			<a title="Organisation Logo" href="AdminHome.html">
				<img src="${userSession.orgLogoPath}" alt="Organisation Logo" class="not-logged-avatar">
			</a>
		</div>
		<button class="button-menu-mobile open-left" title="Menu Mobile"><strong class="fa fa-bars"><span class="hide">Menu Mobile</span></strong></button>
	</div>
	<!-- Button mobile view to collapse sidebar menu -->
	<div class="navbar navbar-default">
        <ul class="header-top">
			<li class="hidden-xs"><a href="Accessibility.html" data-toggle="tooltip" data-placement="bottom" title="Accessibility Options" role="link"><i class="fa fa-universal-access" aria-hidden="true"></i><spring:message code="accessibility.options" text="Accessibility Options"/> </a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" onclick="setcontrast('O')" data-toggle="tooltip" data-placement="bottom" title="Select Orange Theme"> <i class="fa fa-circle fa-lg orange"></i><span class="hide">Orange</span></a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" onclick="setcontrast('B')" data-toggle="tooltip" data-placement="bottom" title="Select Blue Theme"> <i class="fa fa-circle fa-lg blue"></i><span class="hide">Blue</span></a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" onclick="setcontrast('G')" data-toggle="tooltip" data-placement="bottom" title="Select Green Theme"> <i class="fa fa-circle fa-lg green"></i><span class="hide">Green</span></a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" id="decfont" data-toggle="tooltip" data-placement="bottom" title="Font Reduce" role="link">A -</a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" id="norfont" data-toggle="tooltip" data-placement="bottom" title="Font Normal" role="link">A</a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" id="incfont" data-toggle="tooltip" data-placement="bottom" title="Font Increase" role="link">A +</a></li>
			<li class="hidden-xs"><a href="javascript:void(0);" onclick="javascript:toggle_fullscreen()" data-toggle="tooltip" data-placement="bottom" title="Full Screen" role="link"><strong class="fa fa-expand"><span class="hide">Full Screen</span></strong></a></li>
        </ul>
		<div class="container">
			<div class="navbar-collapse2">
				<ul class="nav navbar-nav">
					<li class="center-logo-text"><h1>${userSession.ULBName.lookUpDesc}</h1></li>
				</ul>
			</div>
		</div>
	</div>
</div>
<div id="sdiv"></div><div class="sloading"><img src="css/images/loader.gif" alt="loading" /></div>
<script type="text/javascript" src="js/mainet/sessionExpired.js"></script>