package com.app.HealthNest_bknd_1_5_2.function;

import com.app.HealthNest_bknd_1_5_2.model.Notification;
import com.app.HealthNest_bknd_1_5_2.model.Qualification;
import com.app.HealthNest_bknd_1_5_2.model.Slot;
import com.app.HealthNest_bknd_1_5_2.model.Doctor;
import com.app.HealthNest_bknd_1_5_2.model.Weekday;
import com.app.HealthNest_bknd_1_5_2.model.Specialty;
import com.app.HealthNest_bknd_1_5_2.model.Prescription;
import com.app.HealthNest_bknd_1_5_2.model.Medication;
import com.app.HealthNest_bknd_1_5_2.model.Reminder;
import com.app.HealthNest_bknd_1_5_2.model.SpecialtyCategory;
import com.app.HealthNest_bknd_1_5_2.model.Document;
import com.app.HealthNest_bknd_1_5_2.model.Availability;
import com.app.HealthNest_bknd_1_5_2.model.Chatroom;
import com.app.HealthNest_bknd_1_5_2.model.Patient;
import com.app.HealthNest_bknd_1_5_2.model.Review;
import com.app.HealthNest_bknd_1_5_2.model.ChatMessage;
import com.app.HealthNest_bknd_1_5_2.model.Clinic;
import com.app.HealthNest_bknd_1_5_2.model.Appointment;
import com.app.HealthNest_bknd_1_5_2.model.Payment;




import com.app.HealthNest_bknd_1_5_2.model.complex.Vitals;
import com.app.HealthNest_bknd_1_5_2.model.complex.MedicalInformation;
import com.app.HealthNest_bknd_1_5_2.model.complex.Address;
import com.app.HealthNest_bknd_1_5_2.enums.Gender;
import com.app.HealthNest_bknd_1_5_2.enums.DoctorType;
import com.app.HealthNest_bknd_1_5_2.enums.AppointmentStatus;
import com.app.HealthNest_bknd_1_5_2.enums.PaymentStatus;
import com.app.HealthNest_bknd_1_5_2.enums.NotificationType;
import com.app.HealthNest_bknd_1_5_2.enums.PrescribedItemType;
import com.app.HealthNest_bknd_1_5_2.enums.BookingStatus;
import com.app.HealthNest_bknd_1_5_2.enums.BeforeOrAfter;
import com.app.HealthNest_bknd_1_5_2.enums.ReminderType;
import com.app.HealthNest_bknd_1_5_2.enums.Day;
import com.app.HealthNest_bknd_1_5_2.enums.BookingType;
import com.app.HealthNest_bknd_1_5_2.enums.PaymentMethod;
import com.app.HealthNest_bknd_1_5_2.converter.BookingStatusConverter;
import com.app.HealthNest_bknd_1_5_2.converter.PrescribedItemTypeConverter;
import com.app.HealthNest_bknd_1_5_2.converter.PaymentMethodConverter;
import com.app.HealthNest_bknd_1_5_2.converter.AppointmentStatusConverter;
import com.app.HealthNest_bknd_1_5_2.converter.DayConverter;
import com.app.HealthNest_bknd_1_5_2.converter.BookingTypeConverter;
import com.app.HealthNest_bknd_1_5_2.converter.BeforeOrAfterConverter;
import com.app.HealthNest_bknd_1_5_2.converter.ReminderTypeConverter;
import com.app.HealthNest_bknd_1_5_2.converter.PaymentStatusConverter;
import com.app.HealthNest_bknd_1_5_2.converter.GenderConverter;
import com.app.HealthNest_bknd_1_5_2.converter.NotificationTypeConverter;
import com.app.HealthNest_bknd_1_5_2.converter.DoctorTypeConverter;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmAction;
import com.sap.olingo.jpa.metadata.core.edm.annotation.EdmParameter;
import com.sap.olingo.jpa.metadata.core.edm.mapper.extension.ODataAction;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.transaction.Transactional;

@Component
public class JavaActions implements ODataAction {
    private final EntityManager entityManager;

    public JavaActions(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

	
	
}
  