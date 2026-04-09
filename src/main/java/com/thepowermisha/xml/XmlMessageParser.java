package com.thepowermisha.xml;

import com.thepowermisha.dto.ServerResponse;
import com.thepowermisha.MessageDocument;
import org.apache.xmlbeans.XmlException;

public class XmlMessageParser {

    public static ServerResponse parseResponse(String xml) throws XmlException {
        MessageDocument doc = MessageDocument.Factory.parse(xml);

        MessageDocument.Message.Response.Status status =
                doc.getMessage()
                        .getResponse()
                        .getStatus();

        int code = status.getCode();
        String reason = status.getReason();

        return new ServerResponse(code, reason);
    }
}