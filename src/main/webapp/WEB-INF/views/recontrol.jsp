<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gabani Export - Diamond Import & Export</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0; padding: 0;
            background: #f5f5f5;
        }
        header {
            background: #222;
            color: #fff;
            padding: 20px;
            text-align: center;
        }
        nav {
            background: #444;
            padding: 10px;
            text-align: center;
        }
        nav a {
            color: #fff;
            text-decoration: none;
            margin: 0 15px;
            font-weight: bold;
        }
        nav a:hover {
            color: #ffcc00;
        }
        section {
            padding: 40px;
            max-width: 1000px;
            margin: auto;
            background: #fff;
            margin-top: 20px;
            border-radius: 10px;
            box-shadow: 0 0 10px #ccc;
        }
        h1, h2 {
            color: #333;
        }
        .btn {
            display: inline-block;
            padding: 10px 20px;
            background: #ffcc00;
            color: #222;
            border-radius: 5px;
            text-decoration: none;
            font-weight: bold;
        }
        .btn:hover {
            background: #e6b800;
        }
        footer {
            background: #222;
            color: #fff;
            text-align: center;
            padding: 15px;
            margin-top: 30px;
        }
    </style>
</head>
<body>

    <header>
        <h1>Gabani Export</h1>
        <p>Diamond Import & Export Business</p>
    </header>

    <nav>
        <a href="#">Home</a>
        <a href="#">About Us</a>
        <a href="#">Services</a>
        <a href="#">Contact</a>
    </nav>

    <section>
        <h2>Welcome to Gabani Export</h2>
        <p>
            We are a trusted diamond import and export company, providing high-quality diamonds to clients across the globe.
            With years of experience in the diamond trade, we ensure transparency, trust, and world-class services.
        </p>

        <h2>Our Services</h2>
        <ul>
            <li>Importing high-quality raw and polished diamonds</li>
            <li>Exporting premium diamonds worldwide</li>
            <li>Custom diamond sourcing based on client requirements</li>
            <li>Secure international trade and logistics</li>
        </ul>

        <h2>Contact Us</h2>
        <form action="ContactServlet" method="post">
            <label>Name:</label><br>
            <input type="text" name="name" required><br><br>

            <label>Email:</label><br>
            <input type="email" name="email" required><br><br>

            <label>Message:</label><br>
            <textarea name="message" rows="5" required></textarea><br><br>

            <input type="submit" class="btn" value="Send Message">
        </form>
    </section>

    <footer>
        <p>&copy; <%= java.time.Year.now() %> Gabani Export. All Rights Reserved.</p>
    </footer>

</body>
</html>
