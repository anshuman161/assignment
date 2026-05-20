curl --request POST \
  --url http://localhost:8080/api/portfolio/T001 \
  --header 'Content-Type: application/json' \
  --header 'User-Agent: insomnia/12.5.0' \
  --data '{
  "stock": "AAPL",
  "sector": "TECH",
  "quantity": 100
}'

curl --request POST \
  --url http://localhost:8080/api/orders \
  --header 'Content-Type: application/json' \
  --header 'User-Agent: insomnia/12.5.0' \
  --data '{
  "traderId": "T001",
  "stock": "TSLA",
  "sector": "TECH",
  "quantity": 50,
  "side": "BUY"
}'

curl --request POST \
  --url http://localhost:8080/api/orders \
  --header 'Content-Type: application/json' \
  --header 'User-Agent: insomnia/12.5.0' \
  --data '{
  "traderId": "T001",
  "stock": "AAPL",
  "sector": "TECH",
  "quantity": 20,
  "side": "SELL"
}'

curl --request GET \
  --url http://localhost:8080/api/portfolio/T001 \
  --header 'User-Agent: insomnia/12.5.0'

  curl --request PUT \
  --url http://localhost:8080/api/orders/1/fill \
  --header 'User-Agent: insomnia/12.5.0'

  curl --request PUT \
  --url http://localhost:8080/api/orders/1/cancel \
  --header 'User-Agent: insomnia/12.5.0'
