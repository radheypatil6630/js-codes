package com.api;
import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class ApiMain
{
  public static void main(String args[]) throws IOException,InterruptedException{
   var url="https://api.github.com/users/radheypatil6630";
 var requesst=HttpRequest.newBuilder().GET().uri(URI.create(url)).build();
  
   var client= HttpClient.newBuilder().build();

   var response=client.send(requesst,HttpResponse.BodyHandlers.ofString());

   System.out.println(response.statusCode());
   System.out.println(response.version());//http1/http2
   System.out.println(requesst.version());
  
  System.out.println(response.body());//define the info present in api
 }
}
