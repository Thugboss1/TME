// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fakeplayer;

import java.util.UUID;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.common.util.FakePlayer;

public class XUFakePlayer extends FakePlayer
{
    private static GameProfile XU_PROFILE;
    @Nullable
    private final GameProfile owner;
    @Nullable
    private final String type;
    private final ItemStack[] cachedHandInventory;
    private final ItemStack[] cachedArmorArray;
    
    public XUFakePlayer(final WorldServer world, final GameProfile owner, final String type) {
        super(world, XUFakePlayer.XU_PROFILE);
        this.cachedHandInventory = new ItemStack[2];
        this.cachedArmorArray = new ItemStack[4];
        this.owner = owner;
        this.type = type;
        this.field_71135_a = new FakeServerHandler(this);
        this.func_70105_a(0.0f, 0.0f);
        this.field_71075_bZ.field_75102_a = true;
    }
    
    public void setLocationEdge(final BlockPos offset, final EnumFacing side) {
        final double r = 0.2;
        final double x = offset.func_177958_n() + 0.5 - side.func_82601_c() * r;
        final double y = offset.func_177956_o() + 0.5 - side.func_96559_d() * r;
        final double z = offset.func_177952_p() + 0.5 - side.func_82599_e() * r;
        int pitch = 0;
        int yaw = 0;
        switch (side) {
            case DOWN: {
                pitch = 90;
                yaw = 0;
                break;
            }
            case UP: {
                pitch = -90;
                yaw = 0;
                break;
            }
            case NORTH: {
                yaw = 180;
                pitch = 0;
                break;
            }
            case SOUTH: {
                yaw = 0;
                pitch = 0;
                break;
            }
            case WEST: {
                yaw = 90;
                pitch = 0;
                break;
            }
            case EAST: {
                yaw = 270;
                pitch = 0;
                break;
            }
            default: {
                throw new RuntimeException("Invalid Side (" + side + ")");
            }
        }
        this.func_70012_b(x, y, z, (float)yaw, (float)pitch);
    }
    
    public float func_70047_e() {
        return 0.0f;
    }
    
    public RayTraceResult trace(final double blockReachDistance) {
        final Vec3d vec3d = new Vec3d(this.field_70165_t, this.field_70163_u + this.func_70047_e(), this.field_70161_v);
        final Vec3d vec3d2 = this.getVectorForRotationPublic(this.field_70125_A, this.field_70177_z);
        final Vec3d vec3d3 = vec3d.func_72441_c(vec3d2.field_72450_a * blockReachDistance, vec3d2.field_72448_b * blockReachDistance, vec3d2.field_72449_c * blockReachDistance);
        return this.field_70170_p.func_147447_a(vec3d, vec3d3, false, false, true);
    }
    
    @Nonnull
    public Vec3d getVectorForRotationPublic(final float rotationPitch, final float rotationYaw) {
        return this.func_174806_f(rotationPitch, rotationYaw);
    }
    
    public void clearInventory() {
        this.field_71071_by.func_174888_l();
    }
    
    public void func_184598_c(@Nonnull final EnumHand hand) {
    }
    
    @Nonnull
    public Vec3d func_174824_e(final float partialTicks) {
        return this.getPositionEyes();
    }
    
    @Nonnull
    public Vec3d getPositionEyes() {
        return new Vec3d(this.field_70165_t, this.field_70163_u + this.func_70047_e(), this.field_70161_v);
    }
    
    @Nonnull
    public ITextComponent func_145748_c_() {
        final ITextComponent itextcomponent = (ITextComponent)new TextComponentString("[");
        if (this.type != null) {
            itextcomponent.func_150258_a(this.type);
        }
        else {
            itextcomponent.func_150258_a("XUFakePlayer");
        }
        if (this.owner != null) {
            itextcomponent.func_150258_a(" - ");
            itextcomponent.func_150258_a(this.owner.getName());
        }
        itextcomponent.func_150258_a("]");
        return itextcomponent;
    }
    
    public void updateCooldown() {
        this.field_184617_aD = 20090;
    }
    
    public void updateAttributes() {
        for (final EntityEquipmentSlot entityequipmentslot : EntityEquipmentSlot.values()) {
            Label_0229: {
                ItemStack itemstack = null;
                switch (entityequipmentslot.func_188453_a()) {
                    case HAND: {
                        itemstack = StackHelper.safeCopy(this.cachedHandInventory[entityequipmentslot.func_188454_b()]);
                        break;
                    }
                    case ARMOR: {
                        itemstack = StackHelper.safeCopy(this.cachedArmorArray[entityequipmentslot.func_188454_b()]);
                        break;
                    }
                    default: {
                        break Label_0229;
                    }
                }
                final ItemStack newStack = this.func_184582_a(entityequipmentslot);
                if (!ItemStack.func_77989_b(newStack, itemstack)) {
                    if (StackHelper.isNonNull(itemstack)) {
                        this.func_110140_aT().func_111148_a(itemstack.func_111283_C(entityequipmentslot));
                    }
                    if (StackHelper.isNonNull(newStack)) {
                        this.func_110140_aT().func_111147_b(newStack.func_111283_C(entityequipmentslot));
                    }
                    switch (entityequipmentslot.func_188453_a()) {
                        case HAND: {
                            this.cachedHandInventory[entityequipmentslot.func_188454_b()] = StackHelper.safeCopy(newStack);
                            break;
                        }
                        case ARMOR: {
                            this.cachedArmorArray[entityequipmentslot.func_188454_b()] = StackHelper.safeCopy(newStack);
                            break;
                        }
                    }
                }
            }
        }
    }
    
    static {
        XUFakePlayer.XU_PROFILE = new GameProfile(UUID.fromString("41C82C87-7AfB-4024-BA57-13D2C99CAE77"), "[XU2FakePlayer]");
    }
}
