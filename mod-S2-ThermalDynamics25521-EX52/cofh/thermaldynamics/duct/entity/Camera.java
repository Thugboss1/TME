// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.ImmutableList;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.EnumHandSide;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;

public class Camera extends EntityLivingBase
{
    public Camera() {
        super((World)null);
        this.field_70130_N = 0.0f;
        this.field_70131_O = 0.0f;
        this.func_184224_h(true);
    }
    
    public boolean func_70041_e_() {
        return false;
    }
    
    public ItemStack func_184614_ca() {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_184592_cb() {
        return ItemStack.field_190927_a;
    }
    
    public EnumHandSide func_184591_cq() {
        return EnumHandSide.RIGHT;
    }
    
    public ItemStack func_184582_a(final EntityEquipmentSlot slotIn) {
        return ItemStack.field_190927_a;
    }
    
    public void func_184201_a(final EntityEquipmentSlot slotIn, final ItemStack stack) {
    }
    
    public Iterable<ItemStack> func_184193_aE() {
        return (Iterable<ItemStack>)ImmutableList.of();
    }
    
    public void copyFromEntityTransport(final EntityTransport other, final EntityPlayer player) {
        if (other.pos != null) {
            other.setPosition(0.0);
        }
        if (this.field_70170_p == null) {
            this.field_70170_p = (World)Minecraft.func_71410_x().field_71441_e;
        }
        final double dx = 0.0;
        final double dy = player.func_70033_W() + 0.35;
        final double dz = 0.0;
        this.field_70165_t = other.field_70165_t + dx;
        this.field_70163_u = other.field_70163_u + dy;
        this.field_70161_v = other.field_70161_v + dz;
        this.field_70142_S = other.field_70142_S + dx;
        this.field_70137_T = other.field_70137_T + dy;
        this.field_70136_U = other.field_70136_U + dz;
        this.field_70169_q = other.field_70169_q + dx;
        this.field_70167_r = other.field_70167_r + dy;
        this.field_70166_s = other.field_70166_s + dz;
        this.field_70177_z = player.field_70177_z;
        this.field_70125_A = player.field_70125_A;
        this.field_70126_B = player.field_70126_B;
        this.field_70127_C = player.field_70127_C;
    }
    
    public float func_70047_e() {
        return 0.0f;
    }
}
