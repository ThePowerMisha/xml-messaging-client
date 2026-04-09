package com.thepowermisha.xml;


import com.thepowermisha.MessageDocument;
import org.apache.xmlbeans.XmlOptions;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class XmlMessageBuilder {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String buildRequest(String user, String text){
        MessageDocument doc = MessageDocument.Factory.newInstance();

        MessageDocument.Message message = doc.addNewMessage();
        message.addNewHeader().setTime(LocalDateTime.now().format(FORMATTER));

        MessageDocument.Message.Request request = message.addNewRequest();
        request.setUser(user);
        request.setText(text);

        XmlOptions options = new XmlOptions();
        options.setSavePrettyPrint();
        options.setSaveOuter();

        return doc.xmlText(options).replaceAll("[\\r\\n]+", "");
    }
}
