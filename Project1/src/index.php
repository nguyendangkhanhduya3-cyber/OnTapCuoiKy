<?php
$conn = new mysqli("mysql", "root", "123456", "ontap");

echo "<h1>Nguyen Dang Khanh Duy</h1>";
echo "<h2>Project 1 - PHP Apache MySQL</h2>";
echo "PHP Version: " . phpversion();

if ($conn->connect_error) {
    echo "<h3>Ket noi MySQL that bai</h3>";
} else {
    echo "<h3>Ket noi MySQL thanh cong</h3>";
}
?>