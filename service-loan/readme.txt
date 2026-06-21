# Récupérer le prêt
curl http://localhost:8084/api/loans/1

# Approuver
curl -X PUT http://localhost:8084/api/loans/1/approve

# Voir l'échéancier
curl http://localhost:8084/api/loans/1/schedule

# Rembourser
curl -X POST http://localhost:8084/api/loans/1/repay \
  -H "Content-Type: application/json" \
  -d '{"amount": 416.67}'
  
  # Review
curl -X PUT http://localhost:8084/api/loans/1/review

# Loan inexistant → doit retourner 404 maintenant
curl http://localhost:8084/api/loans/999
  
  
  
  
  
  mvn clean package -DskipTests
docker-compose up --build
