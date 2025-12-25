/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.isag.bussinessservice.global;



import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//import org.apache.http.HttpEntity;
//import org.apache.http.HttpResponse;
//import org.apache.http.client.methods.HttpPost;
//import org.apache.http.entity.mime.MultipartEntityBuilder;
//import org.apache.http.entity.mime.content.FileBody;
//import org.apache.http.impl.client.HttpClientBuilder;
//import org.apache.http.entity.mime.content.StringBody;
//import org.apache.http.entity.ContentType;


import java.io.File;
import java.io.IOException;
import java.util.Locale;
//import org.apache.http.client.HttpClient;

/**
 *
 * @author amr
 */
public class Utility {

    public static Boolean checkContainString(String code) {

        final Pattern standaloneNumber = Pattern.compile("[0-9]");
        Matcher matcher = standaloneNumber.matcher(code);
        int pos = 0;
        int count2 = 0;

        while (matcher.find(pos)) {
            pos = matcher.end();
            count2++;
        }

        Integer diff = code.length() - count2;
        if (diff == 0) {
            return true;
        }
        return false;
    }

    public static Date returnFromDate(Date date) {
        if (date != null) {
            Calendar calendar1 = Calendar.getInstance();
            calendar1.setTime(new Date());
            calendar1.set(Calendar.HOUR_OF_DAY, 0);
            calendar1.set(Calendar.MINUTE, 0);
            calendar1.set(Calendar.SECOND, 0);
            return calendar1.getTime();
        }
        return null;
    }

    public static Date returnToDate(Date date) {
        if (date != null) {
            Calendar calendar1 = Calendar.getInstance();
            calendar1.setTime(new Date());
            calendar1.set(Calendar.HOUR_OF_DAY, 23);
            calendar1.set(Calendar.MINUTE, 59);
            calendar1.set(Calendar.SECOND, 59);
            return calendar1.getTime();
        }
        return null;
    }

    public static Integer calcDays(Date startDate, Date endDate, Integer number) {
        LocalDate startDateNew = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDateNew = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Long monthBetween = ChronoUnit.MONTHS.between(startDateNew, endDateNew);
        return (number * (monthBetween.intValue() + 1));

    }

    public static Integer calcDaysBetween(Date startDate, Date endDate) {
        LocalDate startDateNew = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endDateNew = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Long daysBetween = ChronoUnit.DAYS.between(endDateNew, startDateNew);

        return daysBetween.intValue();

    }

    public static Date sumDateAndNumer(Date date, Integer number) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DAY_OF_MONTH, number);
        date = c.getTime();
        return date;
    }
    
    public static String formateDateWithOutTime(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd").format(date);
    }
    public static String formateDateFrom(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd 00:00:00").format(date);
    }
    public static String formateDateTo(Date date) {
        return new SimpleDateFormat("yyyy-MM-dd 23:59:59").format(date);
    }
    
    
    
//    public static void uploadToEndPoint(File fileToUpload,String name) throws IOException {
//        // Create an instance of HttpClient
//        HttpClient httpClient = HttpClientBuilder.create().build();
//
//        // Create an instance of HttpPost with the REST endpoint URL
//        HttpPost httpPost = new HttpPost("http://educator.igma-it.com/dashboard/upload-thumb.php");
//
//        // Create a File object representing the file to upload
////        File fileToUpload = new File("/path/to/file");
//
//        // Create a MultipartEntityBuilder to build the request body
//        MultipartEntityBuilder builder = MultipartEntityBuilder.create();
//        builder.addPart("thumb", new FileBody(fileToUpload));
//        builder.addPart("name", new StringBody(name, ContentType.TEXT_PLAIN));
////        builder.addPart("file", new FileBody(fileToUpload));
//
//        // Set the request entity
//        HttpEntity multipart = builder.build();
//        httpPost.setEntity(multipart);
//
//        // Execute the request and get the response
//        HttpResponse response = httpClient.execute(httpPost);
//
//        // Print the response status code and message
//        System.out.println("Response status code: " + response.getStatusLine().getStatusCode());
//        System.out.println("Response message: " + response.getStatusLine().getReasonPhrase());
//    }
    
    public static String getArabicDayNameFromDate(Date date) {
        Locale arabicLocale = new Locale("ar", "SA"); // تعيين اللغة العربية والمنطقة
        SimpleDateFormat sdf = new SimpleDateFormat("EEEE", arabicLocale); // تحديد تنسيق اسم اليوم
        return sdf.format(date);
    }
    
    
}
