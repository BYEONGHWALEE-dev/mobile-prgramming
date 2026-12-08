<?php
//PC마다 MySQL 계정이 달라 환경 변수(DB_HOST 등)로 덮어쓸 수 있게 하고, 없으면 실습 기본값을 쓴다
$host = getenv("DB_HOST") !== false ? getenv("DB_HOST") : "localhost";
$user = getenv("DB_USER") !== false ? getenv("DB_USER") : "root";
$pass = getenv("DB_PASS") !== false ? getenv("DB_PASS") : "12345";
$dbname = getenv("DB_NAME") !== false ? getenv("DB_NAME") : "number_baseball";
$conn = new mysqli($host, $user, $pass, $dbname);
if ($conn->connect_error) {
    die("DB 연결 실패: " . $conn->connect_error);
}
//안드로이드 앱에서 전송된 POST 데이터 받기
$player = $_POST['player'] ?? '';
$attempts = $_POST['attempts'] ?? '';
//두 값이 모두 존재하는 경우만 DB에 저장
if($player && $attempts){
    //이름에 작은따옴표가 들어가도 SQL이 깨지지 않도록 값을 바인딩한다
    $stmt = $conn->prepare("INSERT INTO scores (player_name, attempts) VALUES (?, ?)");
    $attempts = (int)$attempts;
    $stmt->bind_param("si", $player, $attempts);
    if ($stmt->execute()) {
        echo "점수 저장 성공!";
    } else {
     echo "오류: " . $stmt->error;
    }
    $stmt->close();
} else {
    echo "데이터 부족";
}
$conn->close();
?>

