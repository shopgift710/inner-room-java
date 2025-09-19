package com.innerroom.utilities;

import com.innerroom.dto.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CommonUtilities {

    @Autowired
    Response response;

    public Response setResponseBody (int code, String message, Object data){
        response.setCode(code);
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    public String generateReferenceId (){
        String referenceId = null;
        referenceId= UUID.randomUUID().toString();
        return referenceId;
    }
}
