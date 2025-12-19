package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * <div>公司名称 : 中国电信万维公司  </div> 
 * <div>项目名称 : HIP     </div> 
 * <div>创建时间 : 2020年12月1日       </div> 
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div> 
 * <div>@version 1.0  				  </div> 
 */
@ApiModel("Json响应数据")
public class JsonResponse<T>
  implements Serializable
{
  private static final long serialVersionUID = -7995058338163551623L;
  @ApiModelProperty("返回码：200为成功")
  private int code;
  @ApiModelProperty("信息")
  private String message;
  @ApiModelProperty("返回数据")
  private T data;
  @ApiModelProperty("总条数")
  private Long count;
  public void setCount(Long count){this.count=count;}
  public Long getCount(){return this.count;}
  public void setData(T data)
  {
    this.data = data;
  }
  public void setMessage(String message)
  {
    this.message = message;
  }
  public void setCode(int code)
  {
    this.code = code;
  }
  public int getCode()
  {
    return this.code;
  }
  public String getMessage()
  {
    return this.message;
  }
  public T getData()
  {
    return this.data;
  }
  private JsonResponse(){
    this.code = 200;
    this.message="执行成功";
  }
  public JsonResponse(T data){
    this.code = 200;
    this.data = data;
  }
  public JsonResponse(T data,Long count){
    this.code = 200;
    this.data = data;
    this.count = count;
  }
  public JsonResponse(int status, String message){
    this.code = (status == 0 ? 200 : status);
    this.message = message;
  }
  public JsonResponse(int status, String message,T data){
    this.code = (status == 0 ? 200 : status);
    this.message = message;
    this.data = data;
  }
  public static <T> JsonResponse<T> ok(){
    return new JsonResponse<>();
  }
  public static <T> JsonResponse<T> ok(String message){
    return new JsonResponse<>(200, message);
  }

  public static <T> JsonResponse<T> ok(T data)
  {
    return new JsonResponse<>(data);
  }
  public static <T> JsonResponse<T> ok(T data,Long count)
  {
    return new JsonResponse<>(data,count);
  }
  public static <T> JsonResponse<T> error(String message)
  {
    return new JsonResponse<>(500, message);
  }
  
  public static <T> JsonResponse<T> error(int errorCode, String message)
  {
    return new JsonResponse<>(errorCode, message);
  }
  public static <T> JsonResponse<T> badRequest(String message)
  {
    return new JsonResponse<>(400, message);
  }

  @Override
  public String toString() {
    return "JsonResponse{" +
            "code=" + code +
            ", message='" + message + '\'' +
            ", data=" + data +
            '}';
  }
}
