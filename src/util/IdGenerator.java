package util;

public class IdGenerator {

    private static Long id=0L;

    public static Long generateId(){
        id=id+1;
        return id;
    }
}