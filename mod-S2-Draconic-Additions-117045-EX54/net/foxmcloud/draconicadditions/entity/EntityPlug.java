// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.entity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.foxmcloud.draconicadditions.items.tools.PortableWiredCharger;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;

public class EntityPlug extends Entity
{
    private EntityPlayer player;
    
    public EntityPlug(final World worldIn) {
        super(worldIn);
        this.init(null);
    }
    
    public EntityPlug(final World worldIn, final EntityPlayer player, final double x, final double y, final double z, final EnumFacing facing) {
        super(worldIn);
        this.init(player);
        float yaw = 0.0f;
        switch (facing) {
            case EAST: {
                this.func_70107_b(x + 0.5, y - 0.5, z);
                yaw = 90.0f;
                break;
            }
            case WEST: {
                this.func_70107_b(x - 0.5, y - 0.5, z);
                yaw = 270.0f;
                break;
            }
            case SOUTH: {
                this.func_70107_b(x, y - 0.5, z + 0.5);
                break;
            }
            case NORTH: {
                this.func_70107_b(x, y - 0.5, z - 0.5);
                yaw = 180.0f;
                break;
            }
            case UP: {
                this.func_70107_b(x, y, z);
                break;
            }
            case DOWN: {
                this.func_70107_b(x, y - 1.0, z);
                break;
            }
        }
        final float pitch = (facing == EnumFacing.UP) ? 90.0f : ((facing == EnumFacing.DOWN) ? -90.0f : 0.0f);
        this.func_70101_b(yaw, pitch);
    }
    
    public EntityPlug(final World worldIn, final EntityPlayer player, final BlockPos pos, final EnumFacing facing) {
        this(worldIn, player, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), facing);
    }
    
    public EntityPlug(final World worldIn, final EntityPlayer player, final Vec3D vec, final EnumFacing facing) {
        this(worldIn, player, vec.x, vec.y, vec.z, facing);
    }
    
    protected void func_70088_a() {
    }
    
    public void func_70030_z() {
        this.field_70170_p.field_72984_F.func_76320_a("entityBaseTick");
        if (this.player != null) {
            ItemStack stack = this.player.func_184614_ca();
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof PortableWiredCharger)) {
                stack = this.player.func_184592_cb();
            }
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof PortableWiredCharger)) {
                this.func_70106_y();
            }
            else if (!this.field_70148_d && !ItemNBTHelper.getBoolean(stack, "pluggedIn", false)) {
                this.func_70106_y();
            }
        }
        else {
            this.func_70106_y();
        }
        this.field_70148_d = false;
        this.field_70170_p.field_72984_F.func_76319_b();
    }
    
    protected void init(final EntityPlayer player) {
        this.func_70105_a(1.0f, 1.0f);
        this.field_70158_ak = true;
        this.player = player;
    }
    
    protected void func_70037_a(final NBTTagCompound compound) {
    }
    
    protected void func_70014_b(final NBTTagCompound compound) {
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
}
