package com.app.HealthNest_bknd_1_5_2.converter;

import com.app.HealthNest_bknd_1_5_2.enums.BookingType;
import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = false)
public class BookingTypeConverter implements AttributeConverter<BookingType, Integer> {

    @Override
    public Integer convertToDatabaseColumn(BookingType bookingType) {
        return bookingType != null ? bookingType.ordinal() : null;
    }

    @Override
    public BookingType convertToEntityAttribute(Integer dbData) {
      if (dbData == null) {
        return null;
      }
		  return BookingType.getBookingType(dbData);
    }
}
