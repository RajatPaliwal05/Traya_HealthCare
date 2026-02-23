# Traya Hair Fix System - Low Level Design (LLD)
## 1. User Onboarding Service
    ### Architecture
![Alt text](HLD/User_Service.png)
    
    ### Key Components

        #### UserController
            ## A. User Register
            - Endpoint: POST /api/v1/users/register

            ## B. User Login
            - Endpoint: POST /api/v1/users/login

            ## C. User Profile Management
            - Endpoint: GET /api/v1/users/profile
              - Endpoint: PUT /api/v1/users/profile

        #### AuthService
            ## A. JWT Token Generation
            - Method: generateToken(userId: string): string
              - Description: Generates a JWT token for authenticated users.

            ## B. JWT Token Validation
            - Method: validateToken(token: string): boolean
              - Description: Validates the provided JWT token and returns true if valid, false otherwise.

        ### User Service
            ## A. User Registration with email/phone verification
            ## B. Profile management
    
        
        #### Data Models
            ## users (PostgreSQL)
            ## user_profiles (PostgreSQL)

## 2. Hair Assessment Service
    ### Architecture
![Alt text](HLD/Assessment_Service.png)

    ### Key Components

        #### AssessmentController
            ## A. Start Hair Assessment
            - Endpoint: POST /api/v1/assessments/start
            - Description: Allows users to create a new hair assessment by providing necessary details.

            ## B. Submit Hair Assessment 
            - Endpoint: POST /api/v1/assessments/{assessmentId}/questions/{questionId}/answer
              - Description: Allows users to submit answers for specific questions in an ongoing hair assessment.

            ## C. Get Assessment Results
            - Endpoint: GET /api/v1/assessments/{assessmentId}/results
              - Description: Retrieves the results of a completed hair assessment, including recommendations.

        
        #### AssessmentService
            ## A. Hair Assessment Logic
            - Method: processAssessment(assessmentId: string): AssessmentResult
              - Description: Processes the answers provided in the hair assessment and generates results based on predefined logic.

            ## B. Recommendation Engine
            - Method: generateRecommendations(assessmentResult: AssessmentResult): Recommendation[]
              - Description: Generates personalized hair care recommendations based on the assessment results.

        #### Data Models
            ## assessments (PostgreSQL)
            ## questions (PostgreSQL)
            ## assessment_results (MongoDB)

        ### AI/ML Integration
            ## A. Image analysis for hair density and scalp health
            - Description: Integrate AI models to analyze user-uploaded images for assessing hair density and scalp health, providing more accurate recommendations.

            ## B. Scoring algorithm based on multiple factors
            - Description: Develop a scoring algorithm that takes into account various factors such as hair type, scalp condition, lifestyle habits, and user preferences to generate a comprehensive hair health score and personalized recommendations.


## 3. Doctor Consultation Service
    ### Architecture
![Alt text](HLD/Consultation_Service.png)

    ### Key Components

        #### ConsultationController
            ## A. Schedule Consultation
            - Endpoint: POST /api/v1/consultations/appointments
              - Description: Allows users to schedule a consultation with a doctor by providing necessary details.

            ## B. Get Consultation Details
            - Endpoint: GET /api/v1/appointments/{consultationId}
              - Description: Retrieves the details of a scheduled consultation, including doctor information and appointment time.

            ## C. Cancel Consultation
            - Endpoint: DELETE /api/v1/consultations/appointments/{appointmentId}
              - Description: Allows users to cancel a scheduled consultation.

            ## D. Reschedule Consultation
            - Endpoint: PUT /api/v1/consultations/appointments/{appointmentId}/reschedule
              - Description: Allows users to reschedule a consultation by providing a new appointment time.

            ## E. List Available Doctors
            - Endpoint: GET /api/v1/consultations/doctors/{doctorId}/availability
              - Description: Retrieves a list of available doctors for consultation, including their specialties and availability.

        
        #### ConsultationService
            ## A. Consultation Scheduling Logic
            - Method: scheduleConsultation(userId: string, doctorId: string, appointmentTime: Date): Consultation
              - Description: Handles the logic for scheduling a consultation, including checking doctor availability and confirming the appointment.

            ## B. Consultation Management
            - Method: getConsultationDetails(consultationId: string): Consultation
              - Description: Retrieves the details of a specific consultation.
        
    
            ## C. Consultation Cancellation and Rescheduling
            - Method: cancelConsultation(consultationId: string): boolean
              - Description: Handles the logic for canceling a consultation and returns true if successful.


            
        #### Data Models
            ## doctors (PostgreSQL)
            ## appointments (PostgreSQL)

## 4. Personalized Recommendation Service
    ### Architecture
![Alt text](HLD/Recommendation_Service.png)

    ### Key Components

        #### RecommendationController
            ## A. Get Personalized Recommendations
            - Endpoint: GET /api/v1/recommendations/personalized
              - Description: Retrieves personalized hair care recommendations for the authenticated user based on their hair assessment results and consultation history.

        #### RecommendationService
            ## A. Personalized Recommendation Logic
            - Method: getPersonalizedRecommendations(userId: string): Recommendation[]
              - Description: Generates personalized hair care recommendations for a user by analyzing their hair assessment results, consultation history, and other relevant factors.

        #### Data Models
            ## user_recommendations (MongoDB)
            ## products (PostgreSQL)
            ## recommendation_feedback (MongoDB)

        ### ML Pipeline
            ## A. Data Collection and Preprocessing
            - Description: Collect and preprocess data from user assessments, consultations, and feedback to train machine learning models for generating personalized recommendations.

            ## B. Model Training and Evaluation
            - Description: Train machine learning models using the collected data and evaluate their performance to ensure accurate and relevant recommendations for users.


## 5. Order Placement Service
    ### Architecture
![Alt text](HLD/Order_Placement_Service.png)

    ### Key Components

        #### OrderController
            ## A. Place Order
            - Endpoint: POST /api/v1/orders
              - Description: Allows users to place an order for recommended hair care products based on their personalized recommendations.

            ## B. Get Order Details
            - Endpoint: GET /api/v1/orders/{orderId}
              - Description: Retrieves the details of a specific order, including product information and order status.

            ## C. Cancel Order
            - Endpoint: DELETE /api/v1/orders/{orderId}
              - Description: Allows users to cancel an existing order.

            ## D. List User Orders
            - Endpoint: GET /api/v1/orders/user/{userId}
              - Description: Retrieves a list of all orders placed by a specific user.

            ## E. Track Order Status
            - Endpoint: GET /api/v1/orders/{orderId}/tracking
              - Description: Retrieves the current status of a specific order, including shipping and delivery information.

        
        #### OrderService
            ## A. Order Processing Logic
            - Method: processOrder(userId: string, productIds: string[]): Order
              - Description: Handles the logic for processing an order, including validating product availability and confirming the order.

            ## B. Order Management
            - Method: getOrderDetails(orderId: string): Order
              - Description: Retrieves the details of a specific order.
        
    
            ## C. Order Cancellation
            - Method: cancelOrder(orderId: string): boolean
              - Description: Handles the logic for canceling an order and returns true if successful.

        #### Data Models
            ## orders (PostgreSQL)
            ## order_items (PostgreSQL)

## 6. Payment Service
    ### Architecture
![Alt text](HLD/Payment_Service.png)

    ### Key Components

        #### PaymentController
            ## A. Initiate Payment
            - Endpoint: POST /api/v1/payments/paymentId}/initiate
              - Description: Creates a new payment session with the payment gateway for a specific order.
            
            ## B. Confirm Payment
            - Endpoint: POST /api/v1/payments/paymentId}/confirm
              - Description: Confirms the payment after receiving a response from the payment gateway.

            ## C. Get Payment Details
            - Endpoint: GET /api/v1/payments/transactions/{transactionId}
              - Description: Retrieves the details of a specific payment, including payment status and transaction information.

            ## D. Refund Payment
            - Endpoint: POST /api/v1/payments/{paymentId}/refund
              - Description: Allows users to request a refund for a specific payment.

        
        #### PaymentService
            ## A. Payment Processing Logic
            - Method: processPayment(userId: string, orderId: string, paymentMethod: string): Payment
              - Description: Handles the logic for processing a payment, including validating payment details and confirming the transaction.

            ## B. Payment Management
            - Method: getPaymentDetails(paymentId: string): Payment
              - Description: Retrieves the details of a specific payment.
        
    
            ## C. Refund Processing
            - Method: processRefund(paymentId: string): boolean
              - Description: Handles the logic for processing a refund and returns true if successful.

        #### Data Models
            ## transactions (PostgreSQL)


## Database Schema Design

    ### PostgreSQL Schema

        ```sql
        -- Users and Authentication
        CREATE TABLE users (
            id BIGSERIAL PRIMARY KEY,
            email VARCHAR(255) UNIQUE NOT NULL,
            phone_number VARCHAR(20) UNIQUE,
            password_hash VARCHAR(255) NOT NULL,
            email_verified BOOLEAN DEFAULT FALSE,
            phone_verified BOOLEAN DEFAULT FALSE,
            status VARCHAR(20) DEFAULT 'ACTIVE',
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        CREATE TABLE user_profiles (
            user_id BIGINT PRIMARY KEY REFERENCES users(id),
            first_name VARCHAR(100),
            last_name VARCHAR(100),
            date_of_birth DATE,
            gender VARCHAR(10),
            profile_image_url VARCHAR(500),
            address TEXT,
            city VARCHAR(100),
            state VARCHAR(100),
            country VARCHAR(100),
            zip_code VARCHAR(20)
        );
        
        -- Assessment System
        CREATE TABLE questions (
            id BIGSERIAL PRIMARY KEY,
            question_text TEXT NOT NULL,
            type VARCHAR(50) NOT NULL,
            category VARCHAR(100),
            weightage INTEGER DEFAULT 1,
            is_active BOOLEAN DEFAULT TRUE,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        CREATE TABLE question_options (
            id BIGSERIAL PRIMARY KEY,
            question_id BIGINT REFERENCES questions(id),
            option_text VARCHAR(500),
            score INTEGER DEFAULT 0,
            is_correct BOOLEAN DEFAULT FALSE
        );
        
        CREATE TABLE assessments (
            id BIGSERIAL PRIMARY KEY,
            user_id BIGINT REFERENCES users(id),
            status VARCHAR(50) DEFAULT 'IN_PROGRESS',
            total_questions INTEGER,
            answered_questions INTEGER DEFAULT 0,
            overall_score DECIMAL(5,2),
            started_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            completed_at TIMESTAMP
        );
        
        -- Doctor Consultation
        CREATE TABLE doctors (
            id BIGSERIAL PRIMARY KEY,
            first_name VARCHAR(100) NOT NULL,
            last_name VARCHAR(100) NOT NULL,
            specialization VARCHAR(200),
            qualification VARCHAR(500),
            experience_years INTEGER,
            profile_image_url VARCHAR(500),
            rating DECIMAL(3,2) DEFAULT 0.0,
            total_consultations INTEGER DEFAULT 0,
            is_active BOOLEAN DEFAULT TRUE,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        CREATE TABLE appointments (
            id BIGSERIAL PRIMARY KEY,
            user_id BIGINT REFERENCES users(id),
            doctor_id BIGINT REFERENCES doctors(id),
            appointment_date_time TIMESTAMP NOT NULL,
            duration_minutes INTEGER DEFAULT 30,
            status VARCHAR(50) DEFAULT 'SCHEDULED',
            video_call_link VARCHAR(500),
            notes TEXT,
            consultation_fee DECIMAL(10,2),
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        -- Products and Orders
        CREATE TABLE products (
            id BIGSERIAL PRIMARY KEY,
            name VARCHAR(255) NOT NULL,
            description TEXT,
            category VARCHAR(100),
            type VARCHAR(100),
            price DECIMAL(10,2) NOT NULL,
            image_url VARCHAR(500),
            is_active BOOLEAN DEFAULT TRUE,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        CREATE TABLE orders (
            id BIGSERIAL PRIMARY KEY,
            user_id BIGINT REFERENCES users(id),
            order_number VARCHAR(50) UNIQUE NOT NULL,
            status VARCHAR(50) DEFAULT 'PENDING',
            total_amount DECIMAL(10,2) NOT NULL,
            discount_amount DECIMAL(10,2) DEFAULT 0,
            shipping_amount DECIMAL(10,2) DEFAULT 0,
            tax_amount DECIMAL(10,2) DEFAULT 0,
            shipping_address JSONB,
            tracking_number VARCHAR(100),
            expected_delivery_date TIMESTAMP,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        );
        
        CREATE TABLE order_items (
            id BIGSERIAL PRIMARY KEY,
            order_id BIGINT REFERENCES orders(id),
            product_id BIGINT REFERENCES products(id),
            quantity INTEGER NOT NULL,
            unit_price DECIMAL(10,2) NOT NULL,
            total_price DECIMAL(10,2) NOT NULL
        );
        
        -- Payment System
        CREATE TABLE transactions (
            id VARCHAR(50) PRIMARY KEY,
            user_id BIGINT REFERENCES users(id),
            order_id BIGINT REFERENCES orders(id),
            payment_gateway VARCHAR(50),
            gateway_transaction_id VARCHAR(100),
            amount DECIMAL(10,2) NOT NULL,
            currency VARCHAR(10) DEFAULT 'INR',
            status VARCHAR(50) DEFAULT 'PENDING',
            type VARCHAR(50) DEFAULT 'PAYMENT',
            payment_method VARCHAR(50),
            failure_reason TEXT,
            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
            completed_at TIMESTAMP
        );
        
        CREATE INDEX idx_users_email ON users(email);
        CREATE INDEX idx_users_phone ON users(phone_number);
        CREATE INDEX idx_assessments_user_id ON assessments(user_id);
        CREATE INDEX idx_appointments_user_id ON appointments(user_id);
        CREATE INDEX idx_appointments_doctor_id ON appointments(doctor_id);
        CREATE INDEX idx_orders_user_id ON orders(user_id);
        CREATE INDEX idx_transactions_user_id ON transactions(user_id);
        CREATE INDEX idx_availability_doctor_id ON availability(doctorId);
        CREATE INDEX idx_availability_date_time ON availability(availableDate, startTime);
        CREATE INDEX idx_availability_status ON availability(status);,
        CREATE INDEX idx_availability_day_of_week ON availability(dayOfWeek);
        CREATE INDEX idx_feedback_user_id ON Feedback(userId);
        CREATE INDEX idx_feedback_type ON Feedback(feedbackType);
        CREATE INDEX idx_feedback_rating ON Feedback(rating);
        CREATE INDEX idx_feedback_created_at ON Feedback(createdAt);
        CREATE INDEX idx_feedback_entity ON Feedback(entityType, entityId);
        CREATE INDEX idx_inventory_product_id ON Inventory(productId);
        CREATE INDEX idx_inventory_sku ON Inventory(sku);
        CREATE INDEX idx_inventory_status ON Inventory(status);
        CREATE INDEX idx_inventory_location ON Inventory(warehouseLocation);
        CREATE INDEX idx_inventory_expiry ON Inventory(expiryDate);
        CREATE INDEX idx_payment_logs_user_id ON PaymentLog(userId);
        CREATE INDEX idx_payment_logs_transaction_id ON PaymentLog(transactionId);
        CREATE INDEX idx_payment_logs_order_id ON PaymentLog(orderId);
        CREATE INDEX idx_payment_logs_status ON PaymentLog(paymentStatus);
        CREATE INDEX idx_payment_logs_gateway ON PaymentLog(paymentGateway);
        CREATE INDEX idx_payment_logs_created_at ON PaymentLog(createdAt);
        CREATE INDEX idx_refunds_user_id ON Refund(userId);
        CREATE INDEX idx_refunds_order_id ON Refund(orderId);
        CREATE INDEX idx_refunds_payment_log_id ON Refund(paymentLogId);
        CREATE INDEX idx_refunds_status ON Refund(refundStatus);
        CREATE INDEX idx_refunds_created_at ON Refund(createdAt);
        CREATE INDEX idx_refunds_refund_id ON Refund(refundId);
        CREATE INDEX idx_responses_user_id ON Response(userId);
        CREATE INDEX idx_responses_type ON Response(responseType);
        CREATE INDEX idx_responses_created_at ON Response(createdAt);
        CREATE INDEX idx_responses_request_id ON Response(requestId);
        
        ```

    ### MongoDB Schema (Recommendations)
        ## User Recommendations Collection
            ```json
            {
                "user_id": "ObjectId",
                "products": [
                    {
                        "product_id": "ObjectId",
                        "product_name": "string",
                        "description": "string",
                        "category": "string",
                        "type": "string",
                        "price": 0.0,
                        "image_url": "string",
                        "recommendation_score": 0.0,
                        "created_at": "timestamp"
                    }
                ],
                "dietPlan": {
                    "plan_id": "ObjectId",
                    "plan_name": "string",
                    "description": "string",
                    "meals": [
                        {
                            "meal_id": "ObjectId",
                            "meal_name": "string",
                            "ingredients": ["string"],
                            "calories": 0,
                            "image_url": "string"
                        }
                    ],
                    "created_at": "timestamp"
                },
                "exercisePlan": {
                    "plan_id": "ObjectId",
                    "plan_name": "string",
                    "description": "string",
                    "exercises": [
                        {
                            "exercise_id": "ObjectId",
                            "exercise_name": "string",
                            "description": "string",
                            "duration_minutes": 0,
                            "image_url": "string"
                        }
                    ]
                },
                "lifestyle": {
                    "sleep_hours": 0,
                    "stress_level": "string",
                    "smoking": false,
                    "alcohol_consumption": false,
                    "created_at": "timestamp"
                },
                "created_at": "timestamp",
                "updated_at": "timestamp"
            }
            ```
        
        ## User Analytics Collection
            ```json
            {
                "user_id": "ObjectId",
                "assessment_results": [
                    {
                        "assessment_id": "ObjectId",
                        "overall_score": 0.0,
                        "category_scores": {
                            "hair_type": 0.0,
                            "scalp_condition": 0.0,
                            "lifestyle_habits": 0.0
                        },
                        "created_at": "timestamp"
                    }
                ],
                "consultation_history": [
                    {
                        "consultation_id": "ObjectId",
                        "doctor_id": "ObjectId",
                        "specialization": "string",
                        "diagnosis": "string",
                        "treatment_plan": "string",
                        "created_at": "timestamp"
                    }
                ],
                "product_interactions": [
                    {
                        "product_id": "ObjectId",
                        "interaction_type": "viewed|purchased|reviewed",
                        "created_at": "timestamp"
                    }
                ],
                "created_at": "timestamp",
                "updated_at": "timestamp"
            }
            ```