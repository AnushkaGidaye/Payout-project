<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Home Page</title>
<!-- Bootstrap 5 CDN Links -->
<link rel="stylesheet" href="../css/bootstrap.min.css">
<link rel="stylesheet" href="../css/all.min.css">
<link rel="stylesheet" href="../css/font-awesome.min.css">
<!-- Custom File's Link -->
<link rel="stylesheet" href="../css/header.css">
<script src="../js/popper.min.js"></script>
<script src="../js/bootstrap.min.js"></script>
<style type="text/css">
#msg {
	font-style: italic;
	color: green;
	font-size: 25px;
	font-style: bold;
}
</style>
</head>
<body>
	<header>
		<nav class="navbar navbar-expand-lg">
			<div class="container">
				<div align="left">
					<a class="navbar-brand"> <img src="../image/logo.jpg"
						class="img" alt="logo"></a>
				</div>
				<div align="center" class="title">
					<b>Payout Process</b>
				</div>
				<div align="right">

					<i aria-hidden="true"></i> <b>Welcome ${user.empid }</b>

					<div class="collapse navbar-collapse" id="navbar-content">
						<form class="d-flex ms-auto">
							<div class="input-group">
								<a class="nav-link scroll" href="../freelook/freelookpage">
<!-- 								<button -->
<!-- 										type="button" class="btn btn-outline-warning"> -->
<!-- 										Back</button> -->
										 </a> <a class="nav-link scroll" href="../user/main"><button
										type="button" class="btn btn-outline-primary">&#127969;
										Home</button> </a> <a class="nav-link scroll"
									href="/Payoutprocess/user/Logout"><button type="button"
										class="btn btn-outline-danger">&#128682; Logout</button></a>
							</div>
						</form>
					</div>
				</div>
			</div>
		</nav>
	</header>

	<section class="my-5"></section>
</body>
</html>