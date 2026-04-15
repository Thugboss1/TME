// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraftforge.items.CapabilityItemHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import java.util.Collection;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.SoundCategory;
import blusunrize.immersiveengineering.common.util.IESounds;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumParticleTypes;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.common.util.inventory.IIEInventory;
import blusunrize.immersiveengineering.common.util.inventory.IEInventoryHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileEntityTurretGun extends TileEntityTurret
{
    public int cycleRender;
    private NonNullList<ItemStack> inventory;
    public boolean expelCasings;
    IItemHandler itemHandler;
    
    public TileEntityTurretGun() {
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.expelCasings = false;
        this.itemHandler = (IItemHandler)new IEInventoryHandler(2, this, 0, new boolean[] { true, false }, new boolean[] { false, true });
    }
    
    @Override
    protected double getRange() {
        return 16.0;
    }
    
    @Override
    protected boolean canActivate() {
        return this.energyStorage.getEnergyStored() >= Config.IEConfig.Machines.turret_gun_consumption && !((ItemStack)this.inventory.get(0)).func_190926_b();
    }
    
    @Override
    protected int getChargeupTicks() {
        return 5;
    }
    
    @Override
    protected int getActiveTicks() {
        return 5;
    }
    
    @Override
    protected boolean loopActivation() {
        return false;
    }
    
    @Override
    protected void activate() {
        final int energy = Config.IEConfig.Machines.turret_gun_consumption;
        final ItemStack bulletStack = (ItemStack)this.inventory.get(0);
        if (!bulletStack.func_190926_b() && this.energyStorage.extractEnergy(energy, true) == energy) {
            final String key = ItemNBTHelper.getString(bulletStack, "bullet");
            final BulletHandler.IBullet bullet = BulletHandler.getBullet(key);
            if (bullet != null && bullet.isValidForTurret()) {
                final ItemStack casing = bullet.getCasing(bulletStack);
                if (this.expelCasings || casing.func_190926_b() || ((ItemStack)this.inventory.get(1)).func_190926_b() || (OreDictionary.itemMatches(casing, (ItemStack)this.inventory.get(1), false) && ((ItemStack)this.inventory.get(1)).func_190916_E() + casing.func_190916_E() <= ((ItemStack)this.inventory.get(1)).func_77976_d())) {
                    this.energyStorage.extractEnergy(energy, false);
                    this.sendRenderPacket();
                    final Vec3d vec = this.getGunToTargetVec(this.target).func_72432_b();
                    final int count = bullet.getProjectileCount(null);
                    if (count == 1) {
                        final Entity entBullet = this.getBulletEntity(this.field_145850_b, vec, bullet);
                        this.field_145850_b.func_72838_d(bullet.getProjectile(null, bulletStack, entBullet, false));
                    }
                    else {
                        for (int i = 0; i < count; ++i) {
                            final Vec3d vecDir = vec.func_72441_c(Utils.RAND.nextGaussian() * 0.1, Utils.RAND.nextGaussian() * 0.1, Utils.RAND.nextGaussian() * 0.1);
                            final Entity entBullet2 = this.getBulletEntity(this.field_145850_b, vecDir, bullet);
                            this.field_145850_b.func_72838_d(bullet.getProjectile(null, bulletStack, entBullet2, false));
                        }
                    }
                    bulletStack.func_190918_g(1);
                    if (bulletStack.func_190916_E() <= 0) {
                        this.inventory.set(0, (Object)ItemStack.field_190927_a);
                    }
                    if (!casing.func_190926_b()) {
                        if (this.expelCasings) {
                            final double cX = this.func_174877_v().func_177958_n() + 0.5;
                            final double cY = this.func_174877_v().func_177956_o() + 1.375;
                            final double cZ = this.func_174877_v().func_177952_p() + 0.5;
                            final Vec3d vCasing = vec.func_178785_b(-1.57f);
                            this.field_145850_b.func_175688_a(EnumParticleTypes.REDSTONE, cX + vCasing.field_72450_a, cY + vCasing.field_72448_b, cZ + vCasing.field_72449_c, 0.0, 0.0, 0.0, new int[] { 1, 0 });
                            final EntityItem entCasing = new EntityItem(this.field_145850_b, cX + vCasing.field_72450_a, cY + vCasing.field_72448_b, cZ + vCasing.field_72449_c, casing.func_77946_l());
                            entCasing.field_70159_w = 0.0;
                            entCasing.field_70181_x = -0.01;
                            entCasing.field_70179_y = 0.0;
                            this.field_145850_b.func_72838_d((Entity)entCasing);
                        }
                        else if (((ItemStack)this.inventory.get(1)).func_190926_b()) {
                            this.inventory.set(1, (Object)casing.func_77946_l());
                        }
                        else {
                            ((ItemStack)this.inventory.get(1)).func_190917_f(casing.func_190916_E());
                        }
                    }
                    SoundEvent sound = bullet.getSound();
                    if (sound == null) {
                        sound = IESounds.revolverFire;
                    }
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.func_174877_v(), sound, SoundCategory.BLOCKS, 1.0f, 1.0f);
                }
            }
        }
    }
    
    protected void sendRenderPacket() {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74757_a("cycle", true);
        ImmersiveEngineering.packetHandler.sendToAll((IMessage)new MessageTileSync(this, tag));
    }
    
    EntityRevolvershot getBulletEntity(final World world, final Vec3d vecDir, final BulletHandler.IBullet type) {
        final Vec3d gunPos = this.getGunPosition();
        final EntityRevolvershot bullet = new EntityRevolvershot(world, gunPos.field_72450_a + vecDir.field_72450_a, gunPos.field_72448_b + vecDir.field_72448_b, gunPos.field_72449_c + vecDir.field_72449_c, 0.0, 0.0, 0.0, type);
        bullet.field_70159_w = vecDir.field_72450_a;
        bullet.field_70181_x = vecDir.field_72448_b;
        bullet.field_70179_y = vecDir.field_72449_c;
        return bullet;
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public boolean isStackValid(final int slot, final ItemStack stack) {
        return true;
    }
    
    @Override
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K && !this.dummy && this.cycleRender > 0) {
            --this.cycleRender;
        }
        super.func_73660_a();
    }
    
    @Override
    public void receiveMessageFromServer(final NBTTagCompound message) {
        if (message.func_74764_b("cycle")) {
            this.cycleRender = 5;
        }
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        super.receiveMessageFromClient(message);
        if (message.func_74764_b("expelCasings")) {
            this.expelCasings = message.func_74767_n("expelCasings");
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.readCustomNBT(nbt, descPacket);
        this.expelCasings = nbt.func_74767_n("expelCasings");
        if (!descPacket) {
            this.inventory = Utils.readInventory(nbt.func_150295_c("inventory", 10), 2);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        super.writeCustomNBT(nbt, descPacket);
        nbt.func_74757_a("expelCasings", this.expelCasings);
        if (!descPacket) {
            nbt.func_74782_a("inventory", (NBTBase)Utils.writeInventory((Collection<ItemStack>)this.inventory));
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (!this.dummy && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && (facing == null || facing == EnumFacing.DOWN || facing == this.facing.func_176734_d())) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (!this.dummy && capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY && (facing == null || facing == EnumFacing.DOWN || facing == this.facing.func_176734_d())) {
            return (T)this.itemHandler;
        }
        return super.getCapability(capability, facing);
    }
}
