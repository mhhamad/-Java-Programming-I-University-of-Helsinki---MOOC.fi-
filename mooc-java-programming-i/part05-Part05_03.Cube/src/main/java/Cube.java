/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author mahmoud
 */
public class Cube {

    private int len;

    public Cube(int len) {
        this.len = len;
    }
    public int volume(){
        return (len*len*len);
    }

    @Override
    public String toString() {
        return "The length of the edge is "+len+" and the volume "+volume() ;//To change body of generated methods, choose Tools | Templates.
    }
    
    
}
