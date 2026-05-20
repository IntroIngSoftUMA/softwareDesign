package org.iis.solid.dependenceinversion;

import org.iis.solid.dependenceinversion.withdip.Fan;
import org.iis.solid.dependenceinversion.withdip.ImprovedLightBulb;
import org.iis.solid.dependenceinversion.withdip.ImprovedSwitch;
import org.iis.solid.dependenceinversion.withoutdip.Switch;

public class Example {
  public static void main(String[] args) {
    // Before DIP - Direct coupling
    System.out.println("Before applying DIP:");
    Switch oldSwitch = new Switch();
    oldSwitch.operate();

    // After DIP - Using abstractions
    System.out.println("\nAfter applying DIP:");

    // Can work with any Switchable device
    ImprovedSwitch lightSwitch = new ImprovedSwitch(new ImprovedLightBulb());
    lightSwitch.operate();

    ImprovedSwitch fanSwitch = new ImprovedSwitch(new Fan());
    fanSwitch.operate();
  }
}
