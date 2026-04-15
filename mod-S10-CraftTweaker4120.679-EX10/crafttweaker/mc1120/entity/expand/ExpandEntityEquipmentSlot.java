// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity.expand;

import crafttweaker.mc1120.entity.MCEntityEquipmentSlot;
import net.minecraft.inventory.EntityEquipmentSlot;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.entity.IEntityEquipmentSlot;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.IEntityEquipmentSlot")
@ZenRegister
public class ExpandEntityEquipmentSlot
{
    private static final IEntityEquipmentSlot MAIN_HAND;
    private static final IEntityEquipmentSlot OFFHAND;
    private static final IEntityEquipmentSlot FEET;
    private static final IEntityEquipmentSlot LEGS;
    private static final IEntityEquipmentSlot CHEST;
    private static final IEntityEquipmentSlot HEAD;
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot mainHand() {
        return ExpandEntityEquipmentSlot.MAIN_HAND;
    }
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot offhand() {
        return ExpandEntityEquipmentSlot.OFFHAND;
    }
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot feet() {
        return ExpandEntityEquipmentSlot.FEET;
    }
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot legs() {
        return ExpandEntityEquipmentSlot.LEGS;
    }
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot chest() {
        return ExpandEntityEquipmentSlot.CHEST;
    }
    
    @ZenMethodStatic
    public static IEntityEquipmentSlot head() {
        return ExpandEntityEquipmentSlot.HEAD;
    }
    
    static {
        MAIN_HAND = new MCEntityEquipmentSlot(EntityEquipmentSlot.MAINHAND);
        OFFHAND = new MCEntityEquipmentSlot(EntityEquipmentSlot.OFFHAND);
        FEET = new MCEntityEquipmentSlot(EntityEquipmentSlot.FEET);
        LEGS = new MCEntityEquipmentSlot(EntityEquipmentSlot.LEGS);
        CHEST = new MCEntityEquipmentSlot(EntityEquipmentSlot.CHEST);
        HEAD = new MCEntityEquipmentSlot(EntityEquipmentSlot.HEAD);
    }
}
