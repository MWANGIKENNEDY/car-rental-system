# Car Rental Management System

A comprehensive Spring Boot 3.x application for managing car rentals, bookings, customers, and payments with full OpenAPI/Swagger documentation.

## 🚀 Features

- **Vehicle Management**: CRUD operations for vehicles with availability tracking
- **Customer Management**: CRUD operations for customer information
- **Booking Management**: Create and manage bookings with automatic price calculation and availability checks
- **Payment Processing**: Mock payment system that automatically marks bookings as paid
- **Availability Checking**: Real-time vehicle availability validation based on existing bookings
- **Interactive API Documentation**: Full Swagger UI with comprehensive API documentation

## 📚 API Documentation

This project includes comprehensive API documentation using OpenAPI 3.0 (Swagger). The interactive documentation provides:

- **Complete API Reference**: All endpoints with detailed descriptions
- **Request/Response Examples**: Sample payloads for all operations
- **Interactive Testing**: Try out APIs directly from the browser
- **Schema Documentation**: Detailed data models and validation rules

### Accessing the API Documentation

Once the application is running, you can access the API documentation at:

- **Swagger UI**: `http://localhost:8080/swagger-ui/index.html`
- **OpenAPI JSON**: `http://localhost:8080/v3/api-docs`
- **OpenAPI YAML**: `http://localhost:8080/v3/api-docs.yaml`

### API Documentation Features

#### 🏷️ Organized by Tags
- **Vehicle Management**: APIs for managing vehicles in the car rental system
- **Customer Management**: APIs for managing customer information  
- **Booking Management**: APIs for managing vehicle bookings and availability
- **Payment Management**: APIs for managing payments and payment processing

#### 📋 Comprehensive Endpoint Documentation
Each API endpoint includes:
- **Summary & Description**: Clear explanation of what the endpoint does
- **Parameters**: Detailed parameter descriptions with validation rules
- **Request Body**: Schema definitions with examples
- **Response Codes**: All possible HTTP status codes with descriptions
- **Response Schema**: Detailed response structure documentation

#### 🔍 Interactive Testing
The Swagger UI allows you to:
- **Execute API calls** directly from the documentation
- **View real responses** with actual data
- **Test different scenarios** with various input parameters
- **Explore API behavior** without writing code

#### 📊 Data Models
Complete schema documentation for all DTOs:
- **VehicleDTO**: Vehicle information with availability status
- **CustomerDTO**: Customer details with validation patterns
- **BookingDTO**: Booking information with calculated pricing
- **PaymentDTO**: Payment details with status tracking

### Sample API Operations

#### Vehicle Management
```http
GET    /api/vehicles              # Get all vehicles
GET    /api/vehicles/available    # Get available vehicles only
GET    /api/vehicles/{id}         # Get specific vehicle
POST   /api/vehicles              # Create new vehicle
PUT    /api/vehicles/{id}         # Update vehicle
DELETE /api/vehicles/{id}         # Delete vehicle
```

#### Booking Management
```http
GET    /api/bookings                                    # Get all bookings
POST   /api/bookings                                    # Create new booking
GET    /api/bookings/availability?vehicleId=1&startDate=2024-01-15&endDate=2024-01-20
                                                        # Check availability
```

#### Customer Management
```http
GET    /api/customers             # Get all customers
POST   /api/customers             # Register new customer
PUT    /api/customers/{id}        # Update customer info
```

#### Payment Processing
```http
GET    /api/payments                    # Get all payments
POST   /api/payments                    # Process payment
GET    /api/payments/booking/{id}       # Get payments for booking
```

## 🛠️ Tech Stack

- **Spring Boot 3.2.0**
- **Spring Data JPA** - Database persistence
- **H2 Database** - In-memory database for development
- **Spring Web** - RESTful API
- **Bean Validation** - Input validation
- **Lombok** - Reduced boilerplate code
- **MapStruct** - DTO to Entity mapping
- **SpringDoc OpenAPI** - API documentation and Swagger UI

## 📸 Swagger UI Screenshots

The application provides a comprehensive Swagger UI interface for API documentation and testing. Here are the key features you'll see:

### Main API Overview
The Swagger UI homepage displays all API endpoints organized by functional areas:
- Vehicle Management APIs (8 endpoints)
- Customer Management APIs (5 endpoints) 
- Booking Management APIs (6 endpoints)
- Payment Management APIs (6 endpoints)

### Interactive API Testing
Each endpoint in the Swagger UI provides:
- **Try it out** button for live API testing
- **Parameter input fields** with validation
- **Request body examples** with proper JSON formatting
- **Response examples** showing expected data structures
- **HTTP status codes** with detailed descriptions

### Schema Documentation
The Swagger UI includes comprehensive schema documentation showing:
- **Data models** for all DTOs (VehicleDTO, CustomerDTO, BookingDTO, PaymentDTO)
- **Validation rules** (required fields, format patterns, value ranges)
- **Enum values** for status fields and payment methods
- **Relationship mappings** between entities

### API Information
The documentation header displays:
- **API Title**: Car Rental Management System API
- **Version**: 1.0.0
- **Description**: Comprehensive REST API for car rental management
- **Server URL**: http://localhost:8080
- **Contact Information**: Support team details

To view the full Swagger UI interface:
1. Start the application using `./mvnw spring-boot:run`
2. Open your browser to `http://localhost:8080/swagger-ui/index.html`
3. Explore the interactive documentation and test the APIs

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+

## 🏃 Running the Application

1. **Clone or navigate to the project directory**
   ```bash
   cd car-rental-ms
   ```

2. **Build the project**
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

   Or using Java directly:
   ```bash
   java -jar target/car-rental-ms-0.0.1-SNAPSHOT.jar
   ```

4. **Access the application**
   - API Base URL: `http://localhost:8080`
   - Swagger UI: `http://localhost:8080/swagger-ui/index.html`
   - H2 Console: `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:testdb`
     - Username: `sa`
     - Password: (leave empty)

## 📁 Database

The application uses H2 in-memory database for development:
- **Database URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: (empty)
- **H2 Console**: `http://localhost:8080/h2-console`

**Note**: The database is recreated on each application restart. For production use, configure a persistent database connection.

## 📡 API Endpoints

### Vehicles

- `GET /api/vehicles` - Get all vehicles
- `GET /api/vehicles/available` - Get available vehicles
- `GET /api/vehicles/{id}` - Get vehicle by ID
- `POST /api/vehicles` - Create a new vehicle
- `PUT /api/vehicles/{id}` - Update a vehicle
- `DELETE /api/vehicles/{id}` - Delete a vehicle

**Vehicle Request Body:**
```json
{
  "model": "Camry",
  "brand": "Toyota",
  "year": 2023,
  "pricePerDay": 50.00,
  "availabilityStatus": "AVAILABLE"
}
```

### Customers

- `GET /api/customers` - Get all customers
- `GET /api/customers/{id}` - Get customer by ID
- `POST /api/customers` - Create a new customer
- `PUT /api/customers/{id}` - Update a customer
- `DELETE /api/customers/{id}` - Delete a customer

**Customer Request Body:**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "phone": "+1-555-0101"
}
```

### Bookings

- `GET /api/bookings` - Get all bookings
- `GET /api/bookings/{id}` - Get booking by ID
- `POST /api/bookings` - Create a new booking
- `PUT /api/bookings/{id}` - Update a booking
- `DELETE /api/bookings/{id}` - Delete a booking
- `GET /api/bookings/availability?vehicleId={id}&startDate={date}&endDate={date}` - Check vehicle availability

**Booking Request Body:**
```json
{
  "customerId": 1,
  "vehicleId": 1,
  "startDate": "2024-01-15",
  "endDate": "2024-01-20"
}
```

**Note:** Total price is automatically calculated based on the number of days and vehicle's price per day.

### Payments

- `GET /api/payments` - Get all payments
- `GET /api/payments/{id}` - Get payment by ID
- `GET /api/payments/booking/{bookingId}` - Get payments by booking ID
- `POST /api/payments` - Create a new payment (mock)
- `PUT /api/payments/{id}` - Update a payment
- `DELETE /api/payments/{id}` - Delete a payment

**Payment Request Body:**
```json
{
  "bookingId": 1,
  "amount": 250.00,
  "paymentMethod": "CREDIT_CARD"
}
```

**Note:** Payments are automatically processed (mock) and mark the associated booking as PAID.

## 🔍 Business Logic

### Vehicle Availability

- Vehicles can have three statuses: `AVAILABLE`, `RENTED`, `MAINTENANCE`
- When creating a booking, the system checks for overlapping bookings
- Vehicles in `MAINTENANCE` status are not available for booking
- When a booking is created, the vehicle status is automatically set to `RENTED`

### Price Calculation

- Total price is automatically calculated: `pricePerDay × number of days`
- Number of days includes both start and end dates (inclusive)
- Example: Booking from Jan 15 to Jan 20 = 6 days

### Payment Processing

- Payment amount must match the booking's total price
- Payments are mock-processed and always succeed
- Upon successful payment, the booking status is automatically updated to `PAID`
- Only one completed payment is allowed per booking

## 📊 Seed Data

The application comes with pre-loaded seed data:

**Vehicles (8):**
- Toyota Camry, Honda Civic, BMW 3 Series, Mercedes-Benz C-Class
- Ford Mustang, Tesla Model 3, Nissan Altima (in maintenance), Audi A4

**Customers (5):**
- John Doe, Jane Smith, Bob Johnson, Alice Williams, Charlie Brown

## 🧪 Testing the API

### Using Swagger UI (Recommended)

The easiest way to test the API is through the interactive Swagger UI:

1. **Start the application**: `./mvnw spring-boot:run`
2. **Open Swagger UI**: Navigate to `http://localhost:8080/swagger-ui/index.html`
3. **Explore endpoints**: Browse through the organized API sections
4. **Test endpoints**: Use the "Try it out" button on any endpoint
5. **View responses**: See real-time API responses with proper formatting

### Using cURL Commands

You can also test the API using command-line tools:

#### Create a Vehicle
```bash
curl -X POST http://localhost:8080/api/vehicles \
  -H "Content-Type: application/json" \
  -d '{
    "model": "Camry",
    "brand": "Toyota",
    "year": 2023,
    "pricePerDay": 50.00,
    "availabilityStatus": "AVAILABLE"
  }'
```

#### Get All Vehicles
```bash
curl -X GET http://localhost:8080/api/vehicles
```

#### Create a Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "+1-555-0101"
  }'
```

#### Create a Booking
```bash
curl -X POST http://localhost:8080/api/bookings \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": 1,
    "vehicleId": 1,
    "startDate": "2024-02-01",
    "endDate": "2024-02-05"
  }'
```

#### Check Vehicle Availability
```bash
curl "http://localhost:8080/api/bookings/availability?vehicleId=1&startDate=2024-02-01&endDate=2024-02-05"
```

#### Process a Payment
```bash
curl -X POST http://localhost:8080/api/payments \
  -H "Content-Type: application/json" \
  -d '{
    "bookingId": 1,
    "amount": 250.00,
    "paymentMethod": "CREDIT_CARD"
  }'
```

### API Response Examples

#### Successful Vehicle Creation
```json
{
  "id": 1,
  "model": "Camry",
  "brand": "Toyota",
  "year": 2023,
  "pricePerDay": 50.00,
  "availabilityStatus": "AVAILABLE"
}
```

#### Booking with Calculated Price
```json
{
  "id": 1,
  "customerId": 1,
  "vehicleId": 1,
  "startDate": "2024-02-01",
  "endDate": "2024-02-05",
  "totalPrice": 250.00,
  "status": "CONFIRMED",
  "customerName": "John Doe",
  "vehicleModel": "Toyota Camry"
}
```

## 🏗️ Project Structure

```
src/main/java/com/carrental/car_rental_ms/
├── config/
│   └── DataInitializer.java          # Seed data initialization
├── controller/
│   ├── VehicleController.java
│   ├── CustomerController.java
│   ├── BookingController.java
│   └── PaymentController.java
├── dto/
│   ├── VehicleDTO.java
│   ├── CustomerDTO.java
│   ├── BookingDTO.java
│   └── PaymentDTO.java
├── entity/
│   ├── Vehicle.java
│   ├── Customer.java
│   ├── Booking.java
│   └── Payment.java
├── exception/
│   └── GlobalExceptionHandler.java   # Global error handling
├── mapper/
│   ├── VehicleMapper.java
│   ├── CustomerMapper.java
│   ├── BookingMapper.java
│   └── PaymentMapper.java
├── repository/
│   ├── VehicleRepository.java
│   ├── CustomerRepository.java
│   ├── BookingRepository.java
│   └── PaymentRepository.java
└── service/
    ├── VehicleService.java
    ├── CustomerService.java
    ├── BookingService.java
    └── PaymentService.java
```

## 🔒 Validation

The application includes comprehensive validation:

- **Vehicles**: Model, brand, year (1900-2100), price per day
- **Customers**: Name, valid email format, phone number format
- **Bookings**: Valid dates, start date before end date, future dates
- **Payments**: Positive amounts, required fields

## 🐛 Error Handling

All errors are handled globally and return appropriate HTTP status codes:
- `400 Bad Request` - Validation errors or business logic violations
- `404 Not Found` - Resource not found (handled by service layer)
- `500 Internal Server Error` - Unexpected errors

Error responses follow this format:
```json
{
  "error": "Error message here"
}
```

For validation errors:
```json
{
  "fieldName": "Validation error message"
}
```

## 📝 Notes

- The database file is created in the `./data/` directory relative to the application root
- All dates should be in `YYYY-MM-DD` format
- The payment system is a mock implementation - all payments succeed automatically
- Vehicle availability is checked in real-time when creating bookings

## 🚧 Future Enhancements

Potential improvements for the system:
- Authentication and authorization
- Integration with real payment gateways
- Email notifications
- Booking cancellation policies
- Vehicle maintenance scheduling
- Reports and analytics
- Multi-currency support

## 📋 Project Status

This project is **GitHub-ready** with:
- ✅ Complete Spring Boot application with REST APIs
- ✅ Comprehensive OpenAPI/Swagger documentation
- ✅ Interactive API testing interface
- ✅ Detailed README with setup instructions
- ✅ Clean code structure with proper separation of concerns
- ✅ Input validation and error handling
- ✅ Professional API design with proper HTTP status codes
- ✅ Docker-ready configuration (H2 in-memory database)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📞 Support

For support and questions:
- **Email**: support@carrental.com
- **Documentation**: Available at `/swagger-ui/index.html` when running
- **API Reference**: Available at `/v3/api-docs` when running

## 🏆 Key Features Demonstrated

This project showcases:
- **Modern Spring Boot 3.x** development practices
- **OpenAPI 3.0** specification and documentation
- **RESTful API** design principles
- **Data validation** and error handling
- **Database relationships** and JPA mappings
- **Business logic implementation** (pricing, availability)
- **Professional code organization** and structure

## 📄 License

This project is provided as-is for educational and development purposes.

