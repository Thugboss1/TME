// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks.tiles;

import com.google.common.base.Predicates;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import tk.zeitheron.botanicadds.net.PacketGaiaPlateEffect;
import net.minecraft.world.WorldServer;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.api.mana.spark.ISparkEntity;
import vazkii.botania.api.mana.spark.SparkHelper;
import tk.zeitheron.botanicadds.init.BlocksBA;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import net.minecraft.entity.item.EntityItem;
import java.util.List;
import tk.zeitheron.botanicadds.api.GaiaPlateRecipes;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.common.block.tile.TileMod;

public class TileGaiaPlate extends TileMod implements ISparkAttachable, ITickable, IItemHandler
{
    private static final BlockPos[] LAPIS_BLOCKS;
    private static final BlockPos[] LIVINGROCK_BLOCKS;
    private static final String TAG_MANA = "mana";
    public GaiaPlateRecipes.RecipeGaiaPlate recipe;
    public int mana;
    public int maxMana;
    List<EntityItem> groundItems;
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos relativePos : TileGaiaPlate.LAPIS_BLOCKS) {
            mb.addComponent(relativePos, BlocksBA.ELVEN_LAPIS_BLOCK.func_176223_P());
        }
        for (final BlockPos relativePos : TileGaiaPlate.LIVINGROCK_BLOCKS) {
            mb.addComponent(relativePos, BlocksBA.DREAMROCK.func_176223_P());
        }
        mb.addComponent(new BlockPos(0, 1, 0), BlocksBA.GAIA_PLATE.func_176223_P());
        mb.setRenderOffset(new BlockPos(0, 1, 0));
        return mb.makeSet();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.groundItems = this.getItems();
        this.recipe = null;
        if (this.recipe != null) {
            this.maxMana = this.recipe.getMana();
        }
        else if ((this.recipe = this.areItemsValid(this.groundItems)) != null) {
            this.maxMana = this.recipe.getMana();
        }
        boolean removeMana = true;
        if (this.hasValidPlatform() && this.recipe != null) {
            removeMana = false;
            final ISparkEntity spark = this.getAttachedSpark();
            if (spark != null) {
                final List<ISparkEntity> sparkEntities = SparkHelper.getSparksAround(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
                for (final ISparkEntity otherSpark : sparkEntities) {
                    if (spark == otherSpark) {
                        continue;
                    }
                    if (otherSpark.getAttachedTile() == null || !(otherSpark.getAttachedTile() instanceof IManaPool)) {
                        continue;
                    }
                    otherSpark.registerTransfer(spark);
                }
            }
            if (this.mana > 0) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
                if (this.field_145850_b instanceof WorldServer) {
                    final WorldServer ws = (WorldServer)this.field_145850_b;
                    final PacketGaiaPlateEffect packet = new PacketGaiaPlateEffect();
                    packet.setPos(this.func_174877_v());
                    for (final EntityPlayer player : ws.field_73010_i) {
                        final EntityPlayerMP playerMP = (EntityPlayerMP)player;
                        if (playerMP.func_174818_b(this.field_174879_c) < 4096.0 && ws.func_184164_w().func_72694_a(playerMP, this.field_174879_c.func_177958_n() >> 4, this.field_174879_c.func_177952_p() >> 4)) {
                            HCNet.INSTANCE.sendTo((IPacket)packet, playerMP);
                        }
                    }
                }
            }
            if (this.mana >= this.maxMana) {
                final List<EntityItem> items = this.getItems();
                final EntityItem item = items.get(0);
                for (final EntityItem otherItem : items) {
                    if (otherItem != item) {
                        otherItem.func_70106_y();
                    }
                    else {
                        item.func_92058_a(this.recipe.getOutput().func_77946_l());
                    }
                }
                this.field_145850_b.func_184148_a((EntityPlayer)null, item.field_70165_t, item.field_70163_u, item.field_70161_v, ModSounds.terrasteelCraft, SoundCategory.BLOCKS, 1.0f, 1.0f);
                this.mana = 0;
                this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
            }
        }
        if (removeMana) {
            this.recieveMana(-1000);
        }
    }
    
    List<EntityItem> getItems() {
        return this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)));
    }
    
    GaiaPlateRecipes.RecipeGaiaPlate areItemsValid(final List<EntityItem> items) {
        for (final GaiaPlateRecipes.RecipeGaiaPlate rgp : GaiaPlateRecipes.gaiaRecipes) {
            if (rgp.matches((IItemHandler)this)) {
                return rgp;
            }
        }
        return null;
    }
    
    boolean hasValidPlatform() {
        return this.checkAll(TileGaiaPlate.LAPIS_BLOCKS, BlocksBA.ELVEN_LAPIS_BLOCK) && this.checkAll(TileGaiaPlate.LIVINGROCK_BLOCKS, BlocksBA.DREAMROCK);
    }
    
    boolean checkAll(final BlockPos[] relPositions, final Block block) {
        for (final BlockPos position : relPositions) {
            if (!this.checkPlatform(position.func_177958_n(), position.func_177952_p(), block)) {
                return false;
            }
        }
        return true;
    }
    
    boolean checkPlatform(final int xOff, final int zOff, final Block block) {
        return this.field_145850_b.func_180495_p(this.field_174879_c.func_177982_a(xOff, -1, zOff)).func_177230_c() == block;
    }
    
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("maxMana", this.maxMana);
    }
    
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.maxMana = cmp.func_74762_e("maxMana");
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public boolean isFull() {
        return this.mana >= this.maxMana;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.max(0, Math.min(this.maxMana, this.mana + mana));
        this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
    }
    
    public boolean canRecieveManaFromBursts() {
        return this.recipe != null;
    }
    
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    public void attachSpark(final ISparkEntity entity) {
    }
    
    public ISparkEntity getAttachedSpark() {
        final List<Entity> sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    public boolean areIncomingTranfersDone() {
        return !this.canRecieveManaFromBursts();
    }
    
    public int getAvailableSpaceForMana() {
        return Math.max(0, this.maxMana - this.getCurrentMana());
    }
    
    public int getSlots() {
        return this.groundItems.size();
    }
    
    public ItemStack getStackInSlot(final int slot) {
        return this.groundItems.get(slot).func_92059_d();
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    static {
        LAPIS_BLOCKS = new BlockPos[] { new BlockPos(1, 0, 0), new BlockPos(-1, 0, 0), new BlockPos(0, 0, 1), new BlockPos(0, 0, -1) };
        LIVINGROCK_BLOCKS = new BlockPos[] { new BlockPos(0, 0, 0), new BlockPos(1, 0, 1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(-1, 0, -1) };
    }
}
