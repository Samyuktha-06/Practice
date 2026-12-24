# What happens when I open https://github.com

1. I type the address in the **browser** and press Enter.
2. The browser asks **DNS** for the **IP address** of github.com.
3. It opens a **TCP** connection to that IP address.
4. **TLS** checks GitHub's certificate and encrypts the connection.
5. The browser sends a GET **request** for the page.
6. GitHub sends back a **response** with a status code (such as 200) and HTML.
7. The browser displays the page, requesting more files like CSS and images.
