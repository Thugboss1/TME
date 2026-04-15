// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items.baubles;

import com.brandon3055.brandonscore.registry.ModConfigProperty;
import com.brandon3055.brandonscore.registry.ModConfigContainer;

@ModConfigContainer(modid = "draconicadditions")
public class BaubleStats
{
    @ModConfigProperty(category = "Bauble Tweaks", name = "Necklace - Base Shield Capacity", comment = "Allows you to adjust the shield capacity of the basic necklace.  Note: This value doubles every upgrade.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "60000000")
    public static int NECKLACE_BASE_SHIELD_CAPACITY;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Necklace - Shield Recharge Cost", comment = "Allows you to adjust the amount of RF that necklaces require to recharge 1 shield point.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "2147483647")
    public static int NECKLACE_SHIELD_RECHARGE_COST;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Necklace - Shield Recovery", comment = "Allows you to adjust how fast the basic necklace is able to recover entropy.  Value is {this number}% every 5 seconds.  Note: This value doubles every upgrade.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "100")
    public static double NECKLACE_SHIELD_RECOVERY;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Necklace - Max Recieve", comment = "Allows you to adjust how fast the basic necklace is able to recieve RF/tick.  Note: This value doubles every upgrade.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "2147483647")
    public static int NECKLACE_MAX_RECIEVE;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Necklace - Base Capacity", comment = "Allows you to adjust how much RF the basic necklace can hold.  Note: This value doubles every upgrade.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "60000000")
    public static int NECKLACE_BASE_CAPACITY;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Inertia Ring - Max Recieve", comment = "Allows you to adjust how fast the ring is able to recieve RF/tick.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "2147483647")
    public static int INERTIA_RING_MAX_RECIEVE;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Inertia Ring - Base Capacity", comment = "Allows you to adjust how much RF the ring can hold.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "60000000")
    public static int INERTIA_RING_BASE_CAPACITY;
    @ModConfigProperty(category = "Bauble Tweaks", name = "Inertia Ring - RF Usage", comment = "Allows you to adjust how much RF/tick the ring uses while the player is flying.", autoSync = true)
    @ModConfigProperty.MinMax(min = "0", max = "2147483647")
    public static int INERTIA_RING_RF_USAGE;
    
    static {
        BaubleStats.NECKLACE_BASE_SHIELD_CAPACITY = 4;
        BaubleStats.NECKLACE_SHIELD_RECHARGE_COST = 500;
        BaubleStats.NECKLACE_SHIELD_RECOVERY = 1.0;
        BaubleStats.NECKLACE_MAX_RECIEVE = 2500;
        BaubleStats.NECKLACE_BASE_CAPACITY = 50000;
        BaubleStats.INERTIA_RING_MAX_RECIEVE = 10000;
        BaubleStats.INERTIA_RING_BASE_CAPACITY = 200000;
        BaubleStats.INERTIA_RING_RF_USAGE = 40;
    }
}
