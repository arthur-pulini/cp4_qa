// Arthur Eduardo Luna Pulini - RM 554848
package org.example;

public class Apdex {

    public double calculoApdex(float quantSatisfatorio, float quantToleravel, int totalAmostras){
        return (quantSatisfatorio + (quantToleravel / 2)) / totalAmostras;
    }
}
