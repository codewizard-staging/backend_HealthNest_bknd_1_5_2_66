package com.app.HealthNest_bknd_1_5_2.integrationtest;
import static io.restassured.module.mockmvc.RestAssuredMockMvc.given;
import static org.hamcrest.CoreMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.app.HealthNest_bknd_1_5_2.SpringApp;
import org.apache.olingo.commons.api.http.HttpStatusCode;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.web.context.WebApplicationContext;

import io.restassured.http.ContentType;
import io.restassured.module.mockmvc.RestAssuredMockMvc;
import io.restassured.path.xml.XmlPath;
import io.restassured.path.xml.element.Node;

@ExtendWith(SpringExtension.class)
@SpringBootTest(classes = SpringApp.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestPropertySource(properties = { "spring.config.location=classpath:application-test.yml" })
class ControllerTest {

  @Autowired
  private JdbcTemplate jdbcTemplate;

  private final ObjectMapper mapper = new ObjectMapper();

  @Autowired
  private WebApplicationContext context;
  @LocalServerPort
  private int port;

  @BeforeEach
  void setup() {
    RestAssuredMockMvc.webAppContextSetup(context);
  }

  
  
   private JsonNode getJSONFromFile(String filePath) throws IOException {
    try(InputStream in=Thread.currentThread().getContextClassLoader().getResourceAsStream(filePath)){
      JsonNode jsonNode = mapper.readValue(in, JsonNode.class);
      return jsonNode;
    }
    catch(Exception e){
      throw new RuntimeException(e);
    }
  }
  
  private String getPayload(String filePath) throws IOException {
	  String jsonString = mapper.writeValueAsString( getJSONFromFile(filePath) );
	  return jsonString;
  }

  @Test
  void testRetrieveServiceDocument() {
    final String xml = given()
        .accept(ContentType.XML)
        .when()
        .get("/HealthNest_bknd_1_5_2/")
        .then()
        .statusCode(HttpStatusCode.OK.getStatusCode())
        .contentType(ContentType.XML)
        .extract()
        .asString();

    final XmlPath path = new XmlPath(xml);
    final Collection<Node> n = ((Node) ((Node) path.get("service")).get("workspace")).get("collection");
    assertNotNull(n);
    assertFalse(n.isEmpty());
  }

  @Test
  void  testRetrieveMetadataDocument() {
    final String xml = given()
        .when()
        .get("/HealthNest_bknd_1_5_2/$metadata")
        .then()
        .statusCode(HttpStatusCode.OK.getStatusCode())
        .contentType(ContentType.XML)
        .extract()
        .asString();

    final XmlPath path = new XmlPath(xml);
    final Node n = ((Node) ((Node) path.get("edmx:Ed mx")).get("DataServices")).get("Schema");
    assertNotNull(n);
    assertEquals("HealthNest_bknd_1_5_2", n.getAttribute("Namespace"));
    assertNotNull(n.get("EntityContainer"));
  }

	

	
  @Test
  void  testCreatePrescriptionInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("PrescriptionInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Prescriptions")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsPrescription() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("PrescriptionInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Prescriptions")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Prescriptions?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).PrescriptionId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Prescriptions/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateAvailabilityInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("AvailabilityInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Availabilities")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsAvailability() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("AvailabilityInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Availabilities")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Availabilities?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).AvailabiltyId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Availabilities/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateAppointmentInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("AppointmentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Appointments")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsAppointment() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("AppointmentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Appointments")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Appointments?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).AppointmentId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Appointments/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateReminderInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("ReminderInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Reminders")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsReminder() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("ReminderInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Reminders")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Reminders?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).ReminderId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Reminders/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateSpecialtyCategoryInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("SpecialtyCategoryInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/SpecialtyCategories")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsSpecialtyCategory() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("SpecialtyCategoryInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/SpecialtyCategories")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/SpecialtyCategories?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).Name", equalTo("'<<replace_with_keyFieldValue>>'"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/SpecialtyCategories/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateChatMessageInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("ChatMessageInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/ChatMessages")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsChatMessage() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("ChatMessageInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/ChatMessages")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/ChatMessages?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).ChatMessageId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/ChatMessages/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateChatroomInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("ChatroomInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Chatrooms")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsChatroom() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("ChatroomInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Chatrooms")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Chatrooms?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).ChatroomId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Chatrooms/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreatePatientInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("PatientInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Patients")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsPatient() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("PatientInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Patients")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Patients?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).PatientId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Patients/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateDoctorInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("DoctorInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Doctors")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsDoctor() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("DoctorInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Doctors")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Doctors?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).DoctorId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Doctors/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateReviewInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("ReviewInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Reviews")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsReview() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("ReviewInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Reviews")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Reviews?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).ReviewId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Reviews/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateDocumentInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("DocumentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Documents")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsDocument() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("DocumentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Documents")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Documents?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).DocId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Documents/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateNotificationInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("NotificationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Notifications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsNotification() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("NotificationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Notifications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Notifications?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).NotificationId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Notifications/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateSpecialtyInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("SpecialtyInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Specialties")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsSpecialty() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("SpecialtyInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Specialties")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Specialties?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).DocSpeId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Specialties/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateClinicInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("ClinicInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Clinics")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsClinic() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("ClinicInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Clinics")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Clinics?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).ClinicId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Clinics/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateWeekdayInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("WeekdayInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Weekdays")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsWeekday() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("WeekdayInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Weekdays")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Weekdays?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).WeekdayId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Weekdays/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateQualificationInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("QualificationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Qualifications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsQualification() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("QualificationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Qualifications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Qualifications?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).QualificationId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Qualifications/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreatePaymentInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("PaymentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Payments")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsPayment() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("PaymentInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Payments")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Payments?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).PaymentId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Payments/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateMedicationInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("MedicationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Medications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsMedication() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("MedicationInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Medications")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Medications?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).MedicationId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Medications/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
	

	
  @Test
  void  testCreateSlotInstance() throws IOException {
    given()
        .contentType("application/json")
        .body(getPayload("SlotInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Slots")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
    
  }
	
	
  
   
  
   @Test
  public void testSystemFilterOptionsSlot() throws IOException {
  
  given()
        .contentType("application/json")
        .body(getPayload("SlotInstance.json"))
        .when()
        .post("/HealthNest_bknd_1_5_2/Slots")
        .then()
        .statusCode(HttpStatusCode.CREATED.getStatusCode());
   given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Slots?$top=1")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body("value.get(0).SlotId", equalTo("<<replace_with_keyFieldValue>>"))
            .body("value.size()", is(1));
    given()
            .when()
            .get("/HealthNest_bknd_1_5_2/Slots/$count")
            .then()
            .statusCode(HttpStatusCode.fromStatusCode(200).getStatusCode())
            .body(is("1"));
            
            
    
    } 
	
           
       
  
  
  
  
 
  @AfterEach
  void  teardown() {
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Prescription");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Availability");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Appointment");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Reminder");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.SpecialtyCategory");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.ChatMessage");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Chatroom");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Patient");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Doctor");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Review");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Document");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Notification");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Specialty");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Clinic");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Weekday");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Qualification");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Payment");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Medication");
    jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.Slot");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorPatientAppointments");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorAvailabilities");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorCertifications");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.AppointmentDocuments");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorDoctorChatrooms");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorWeeklyScheduleByDays");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorPayments");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.DoctorQualifications");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.AppointmentReminders");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.PrescriptionMeds");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.ClinicDoctors");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.PatientAppointments");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.SpecialtyAvailableDocs");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.AvailabilitySlots");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.ChatroomChats");
     jdbcTemplate.execute("DELETE FROM healthnest_bknd_1_5_2_377.PatientChatrooms");

    RestAssuredMockMvc.reset();
  }
}
