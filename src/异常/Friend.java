package 异常;

public class Friend {
    private String name;

    private String age;

    public String getAge() {
        return age;
    }

    public Friend() {
    }

    public Friend(String name, String age) {
        this.name = name;
        this.age = age;
    }

    public void setAge(String age) {
        for (int i = 0; i < age.length(); i++) {
            if(!Character.isDigit(age.charAt(i))){
                throw new RuntimeException("年龄格式有误");
            }
        }


        int ageInt = Integer.parseInt(age);
        if(ageInt < 18){
            throw new RuntimeException("年龄太小");
        }else if(ageInt > 40){
            throw new RuntimeException("年龄太大");
        }else {
            this.age = age;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.length() < 3 || name.length() > 10){
            throw new RuntimeException("姓名长度错误");
        }
        this.name = name;
    }
}
