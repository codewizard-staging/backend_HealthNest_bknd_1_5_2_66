package com.app.HealthNest_bknd_1_5_2.converter;

import com.app.HealthNest_bknd_1_5_2.enums.BookingStatus;
import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = false)
public class BookingStatusConverter implements AttributeConverter<BookingStatus, Integer> {

    @Override
    public Integer convertToDatabaseColumn(BookingStatus bookingStatus) {
        return bookingStatus != null ? bookingStatus.ordinal() : null;
    }

    @Override
    public BookingStatus convertToEntityAttribute(Integer dbData) {
      if (dbData == null) {
        return null;
      }
		  return BookingStatus.getBookingStatus(dbData);
    }
}
