package com.zdww.agro.manager.utils;

import javax.script.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月07日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
public class GroovyUtil {
    private static final ScriptEngineManager FACTORY = new ScriptEngineManager();
    /**
     * @param script 脚本
     * @param method 方法
     * @param params 参数
     * @throws ScriptException 脚本异常
     * @throws NoSuchMethodException 方法调用异常
     */
    public static Object executeGroovy(String script, String method, Map<String,Object> params,Object... args) throws ScriptException, NoSuchMethodException {
        //每次生成一个engine实例
        ScriptEngine engine = FACTORY.getEngineByName("groovy");
        if(params!=null&&params.size()>0){
            Bindings binding = engine.createBindings();
            for(Map.Entry<String,Object> entry:params.entrySet()){
                binding.put(entry.getKey(),entry.getValue());
            }
            engine.eval(script, binding);
        }else{
            engine.eval(script);
        }
        return ((Invocable) engine).invokeFunction(method, args);
    }

    /**
        public static void main(String[] args) throws ScriptException, NoSuchMethodException {
            String script1 ="def getTime(){return date.getTime();}";
            String script2 ="def sayHello(name,age){return 'Hello,I am ' + name + ',age' + age;}";
            HashMap<String, Object> param = new HashMap<>();
            param.put("date",new Date());
            executeGroovy(script1,"getTime",param);
            executeGroovy(script2,"sayHello",null,"zhangshang",new Integer(2432));
        }
     */
}
