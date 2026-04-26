package org.example.pojo;

public class Student {
    private Integer id;
    private  String msg;
    private Object data;
    public Integer getId() {
        return id;
    }

    public Student(Integer id, String msg, Object data) {
        this.id = id;
        this.msg = msg;
        this.data = data;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", msg='" + msg + '\'' +
                ", data=" + data +
                '}';
    }

    public static Student create(Object data){
        return new Student(1,"success",data);
    }
    public static Student create(){
        return new Student(1,"success",null);
    }
    public static Student error(String msg){
        return new Student(1,msg,null);
    }


}
