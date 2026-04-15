// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3i;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.SoundEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.internal.IManaNetwork;
import vazkii.botania.api.BotaniaAPI;
import java.awt.Color;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.mana.IManaPool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;

public class SubTileFunctional extends SubTileEntity
{
    public static final int LINK_RANGE = 10;
    private static final String TAG_MANA = "mana";
    private static final String TAG_POOL_X = "poolX";
    private static final String TAG_POOL_Y = "poolY";
    private static final String TAG_POOL_Z = "poolZ";
    public int mana;
    public int redstoneSignal;
    int sizeLastCheck;
    TileEntity linkedPool;
    public int knownMana;
    BlockPos cachedPoolCoordinates;
    
    public SubTileFunctional() {
        this.redstoneSignal = 0;
        this.sizeLastCheck = -1;
        this.linkedPool = null;
        this.knownMana = -1;
        this.cachedPoolCoordinates = null;
    }
    
    public boolean acceptsRedstone() {
        return false;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        this.linkPool();
        if (this.linkedPool != null && this.isValidBinding()) {
            final IManaPool pool = (IManaPool)this.linkedPool;
            final int manaInPool = pool.getCurrentMana();
            final int manaMissing = this.getMaxMana() - this.mana;
            final int manaToRemove = Math.min(manaMissing, manaInPool);
            pool.recieveMana(-manaToRemove);
            this.addMana(manaToRemove);
        }
        if (this.acceptsRedstone()) {
            this.redstoneSignal = 0;
            for (final EnumFacing dir : EnumFacing.field_82609_l) {
                final int redstoneSide = this.supertile.func_145831_w().func_175651_c(this.supertile.func_174877_v().func_177972_a(dir), dir);
                this.redstoneSignal = Math.max(this.redstoneSignal, redstoneSide);
            }
        }
        if (this.supertile.func_145831_w().field_72995_K) {
            final double particleChance = 1.0 - this.mana / (double)this.getMaxMana() / 3.5;
            final Color color = new Color(this.getColor());
            if (Math.random() > particleChance) {
                BotaniaAPI.internalHandler.sparkleFX(this.supertile.func_145831_w(), this.supertile.func_174877_v().func_177958_n() + 0.3 + Math.random() * 0.5, this.supertile.func_174877_v().func_177956_o() + 0.5 + Math.random() * 0.5, this.supertile.func_174877_v().func_177952_p() + 0.3 + Math.random() * 0.5, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, (float)Math.random(), 5);
            }
        }
    }
    
    public void linkPool() {
        boolean needsNew = false;
        if (this.linkedPool == null) {
            needsNew = true;
            if (this.cachedPoolCoordinates != null) {
                needsNew = false;
                if (this.supertile.func_145831_w().func_175667_e(this.cachedPoolCoordinates)) {
                    needsNew = true;
                    final TileEntity tileAt = this.supertile.func_145831_w().func_175625_s(this.cachedPoolCoordinates);
                    if (tileAt != null && tileAt instanceof IManaPool && !tileAt.func_145837_r()) {
                        this.linkedPool = tileAt;
                        needsNew = false;
                    }
                    this.cachedPoolCoordinates = null;
                }
            }
        }
        else {
            final TileEntity tileAt = this.supertile.func_145831_w().func_175625_s(this.linkedPool.func_174877_v());
            if (tileAt != null && tileAt instanceof IManaPool) {
                this.linkedPool = tileAt;
            }
        }
        if (needsNew && this.ticksExisted == 1) {
            final IManaNetwork network = BotaniaAPI.internalHandler.getManaNetworkInstance();
            final int size = network.getAllPoolsInWorld(this.supertile.func_145831_w()).size();
            if (BotaniaAPI.internalHandler.shouldForceCheck() || size != this.sizeLastCheck) {
                this.linkedPool = network.getClosestPool(this.supertile.func_174877_v(), this.supertile.func_145831_w(), 10);
                this.sizeLastCheck = size;
            }
        }
    }
    
    public void linkToForcefully(final TileEntity pool) {
        this.linkedPool = pool;
    }
    
    public void addMana(final int mana) {
        this.mana = Math.min(this.getMaxMana(), this.mana + mana);
    }
    
    @Override
    public boolean onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return false;
        }
        this.knownMana = this.mana;
        final SoundEvent evt = (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(SubTileFunctional.DING_SOUND_EVENT);
        if (evt != null) {
            player.func_184185_a(evt, 0.1f, 1.0f);
        }
        return super.onWanded(player, wand);
    }
    
    public int getMaxMana() {
        return 20;
    }
    
    public int getColor() {
        return 16777215;
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        final int x = cmp.func_74762_e("poolX");
        final int y = cmp.func_74762_e("poolY");
        final int z = cmp.func_74762_e("poolZ");
        this.cachedPoolCoordinates = ((y < 0) ? null : new BlockPos(x, y, z));
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        if (this.cachedPoolCoordinates != null) {
            cmp.func_74768_a("poolX", this.cachedPoolCoordinates.func_177958_n());
            cmp.func_74768_a("poolY", this.cachedPoolCoordinates.func_177956_o());
            cmp.func_74768_a("poolZ", this.cachedPoolCoordinates.func_177952_p());
        }
        else {
            final int x = (this.linkedPool == null) ? 0 : this.linkedPool.func_174877_v().func_177958_n();
            final int y = (this.linkedPool == null) ? -1 : this.linkedPool.func_174877_v().func_177956_o();
            final int z = (this.linkedPool == null) ? 0 : this.linkedPool.func_174877_v().func_177952_p();
            cmp.func_74768_a("poolX", x);
            cmp.func_74768_a("poolY", y);
            cmp.func_74768_a("poolZ", z);
        }
    }
    
    @Override
    public BlockPos getBinding() {
        if (this.linkedPool == null) {
            return null;
        }
        return this.linkedPool.func_174877_v();
    }
    
    @Override
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        int range = 10;
        range *= range;
        final double dist = pos.func_177951_i((Vec3i)this.supertile.func_174877_v());
        if (range >= dist) {
            final TileEntity tile = player.field_70170_p.func_175625_s(pos);
            if (tile instanceof IManaPool) {
                this.linkedPool = tile;
                return true;
            }
        }
        return false;
    }
    
    public boolean isValidBinding() {
        return this.linkedPool != null && this.linkedPool.func_145830_o() && !this.linkedPool.func_145837_r() && this.supertile.func_145831_w().func_175668_a(this.linkedPool.func_174877_v(), false) && this.supertile.func_145831_w().func_175625_s(this.linkedPool.func_174877_v()) == this.linkedPool;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final String name = I18n.func_135052_a("tile.botania:flower." + this.getUnlocalizedName() + ".name", new Object[0]);
        final int color = this.getColor();
        BotaniaAPI.internalHandler.drawComplexManaHUD(color, this.knownMana, this.getMaxMana(), name, res, BotaniaAPI.internalHandler.getBindDisplayForFlowerType(this), this.isValidBinding());
    }
}
