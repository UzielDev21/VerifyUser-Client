package com.SistemaConCorreo.VerifyUser_Client.ML;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

public class Result<T> {

    public boolean correct;
    public String errorMessage;
    public Exception ex;
    public T object;
    public List<T> objects;

}
