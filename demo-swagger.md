# Swagger UI Demo Guide

## Accessing the Swagger UI

1. **Start the Application**
   ```bash
   ./mvnw spring-boot:run
   ```

2. **Open Swagger UI**
   Navigate to: `http://localhost:8080/swagger-ui/index.html`

## What You'll See in Swagger UI

### 1. API Overview
- **Title**: Car Rental Management System API
- **Version**: 1.0.0
- **Description**: Comprehensive REST API for car rental management
- **Server**: http://localhost:8080

### 2. API Sections (Tags)
The API is organized into 4 main sections:

#### 🚗 Vehicle Management (8 endpoints)
- `GET /api/vehicles` - Get all vehicles
- `POST /api/vehicles` - Create new vehicle
- `GET /api/vehicles/available` - Get available vehicles
- `GET /api/vehicles/{id}` - Get vehicle by ID
- `PUT /api/vehicles/{id}` - Update vehicle
- `DELETE /api/vehicles/{id}` - Delete vehicle

#### 👥 Customer Management (5 endpoints)
- `GET /api/customers` - Get all customers
- `POST /api/customers` - Create new customer
- `GET /api/customers/{id}` - Get customer by ID
- `PUT /api/customers/{id}` - Update customer
- `DELETE /api/customers/{id}` - Delete customer

#### 📅 Booking Management (6 endpoints)
- `GET /api/bookings` - Get all bookings
- `POST /api/bookings` - Create new booking
- `GET /api/bookings/{id}` - Get booking by ID
- `PUT /api/bookings/{id}` - Update booking
- `DELETE /api/bookings/{id}` - Delete booking
- `GET /api/bookings/availability` - Check vehicle availability

#### 💳 Payment Management (6 endpoints)
- `GET /api/payments` - Get all payments
- `POST /api/payments` - Process payment
- `GET /api/payments/{id}` - Get payment by ID
- `PUT /api/payments/{id}` - Update payment
- `DELETE /api/payments/{id}` - Delete payment
- `GET /api/payments/booking/{bookingId}` - Get payments by booking

### 3. Interactive Features

#### Try It Out
- Click "Try it out" on any endpoint
- Fill in required parameters
- Click "Execute" to make real API calls
- View responses in real-time

#### Request/Response Examples
- See sample request bodies with proper JSON formatting
- View expected response structures
- Understand HTTP status codes and their meanings

#### Schema Documentation
- Complete data model documentation
- Field validation rules and constraints
- Enum values for status fields
- Required vs optional fields

### 4. Data Models
The Swagger UI includes detailed schema documentation for:

#### VehicleDTO
```json
{
  "id": 1,
  "model": "string",
  "brand": "string", 
  "year": 2023,
  "pricePerDay": 50.00,
  "availabilityStatus": "AVAILABLE"
}
```

#### CustomerDTO
```json
{
  "id": 1,
  "name": "string",
  "email": "user@example.com",
  "phone": "+1-555-0101"
}
```

#### BookingDTO
```json
{
  "id": 1,
  "customerId": 1,
  "vehicleId": 1,
  "startDate": "2024-01-15",
  "endDate": "2024-01-20",
  "totalPrice": 250.00,
  "status": "CONFIRMED"
}
```

#### PaymentDTO
```json
{
  "id": 1,
  "bookingId": 1,
  "amount": 250.00,
  "paymentMethod": "CREDIT_CARD",
  "status": "COMPLETED",
  "paymentDate": "2024-01-15T10:30:00Z"
}
```

## Testing Workflow

1. **Create a Vehicle** using `POST /api/vehicles`
2. **Create a Customer** using `POST /api/customers`
3. **Check Availability** using `GET /api/bookings/availability`
4. **Create a Booking** using `POST /api/bookings`
5. **Process Payment** using `POST /api/payments`
6. **View Results** using the various GET endpoints

## Screenshots Description

When viewing the Swagger UI, you'll see:

1. **Header Section**: API title, version, and description
2. **Server Information**: Base URL for API calls
3. **Expandable Sections**: Each API group can be expanded/collapsed
4. **Endpoint Details**: Method, path, description for each endpoint
5. **Parameter Forms**: Interactive forms for testing endpoints
6. **Response Viewer**: Real-time API response display
7. **Schema Browser**: Detailed data model documentation

The interface provides a complete, professional API documentation experience that allows both developers and non-technical users to understand and test the API functionality.