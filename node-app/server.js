const http = require('http');

const server = http.createServer((req, res) => {
    res.writeHead(200, {'Content-Type': 'text/html; charset=utf-8'});
    res.end('<h1>Nguyen Dang Khanh Duy</h1><h2>On tap CI/CD - Version 2</h2>');
});

server.listen(process.env.PORT || 3000, '0.0.0.0');