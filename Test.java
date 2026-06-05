import java.util.*;
class Arrayobjects{
    int id;
    String name;
    int marks;
}
public class Test{
    public static void main(String[[args){
        
Arrayobjects s1=new Arrayobjects();
s1.id=1;
s1.name="jashu";
s1.marks=78;
Arrayobjects s2=new Arrayobjects();
s2.id=2
s2.name="varshi";
s2.marks=56;
Arrayobjects s3=new Arrayobjects();
s3.id=3;
s3.name="gouthu";
s3.marks=45;
    Arrayobjects arr[]=new Arrayobjects[3];
    arr[0]=s1;
    arr[1]=s2;
    arr[2]=s3;
    for(int i=0;i<3;i++){
        System.out.println(arr[i].id+" "+arr[i].name+" "+arr[i].marks);
    }
}
}
