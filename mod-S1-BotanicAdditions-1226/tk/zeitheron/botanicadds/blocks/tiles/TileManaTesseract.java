// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks.tiles;

import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.HUDHandler;
import tk.zeitheron.botanicadds.init.BlocksBA;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import com.google.common.base.Predicates;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import vazkii.botania.api.mana.ManaNetworkEvent;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.item.EnumDyeColor;
import java.util.List;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.UUID;
import java.util.Map;
import tk.zeitheron.botanicadds.utils.ILastManaAknowledgedTile;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import com.zeitheron.hammercore.tile.TileSyncableTickable;

public class TileManaTesseract extends TileSyncableTickable implements ISparkAttachable, IManaPool, ILastManaAknowledgedTile
{
    public static final Map<UUID, Int2ObjectMap<List<TileManaTesseract>>> TESSERACTS;
    public static final int MANA_CAP = 50000;
    public int mana;
    public EnumDyeColor color;
    public UUID owner;
    public int channel;
    public int lastKnownMana;
    
    public TileManaTesseract() {
        this.color = EnumDyeColor.WHITE;
        this.owner = UUID.randomUUID();
        this.lastKnownMana = -1;
    }
    
    public static void addTesseract(final TileManaTesseract tile) {
        final List<TileManaTesseract> l = getTesseracts(tile);
        if (!l.contains(tile)) {
            l.add(tile);
        }
    }
    
    public static void removeTesseract(final TileManaTesseract tile) {
        final List<TileManaTesseract> l = getTesseracts(tile);
        if (l.contains(tile)) {
            l.add(tile);
            if (l.isEmpty()) {
                Int2ObjectMap<List<TileManaTesseract>> channels = TileManaTesseract.TESSERACTS.get(tile.owner);
                if (channels == null) {
                    TileManaTesseract.TESSERACTS.put(tile.owner, channels = (Int2ObjectMap<List<TileManaTesseract>>)new Int2ObjectArrayMap());
                }
                channels.remove(tile.channel);
            }
        }
    }
    
    public static List<TileManaTesseract> getTesseracts(final TileManaTesseract tile) {
        if (tile.field_145850_b.field_72995_K) {
            return new ArrayList<TileManaTesseract>();
        }
        Int2ObjectMap<List<TileManaTesseract>> channels = TileManaTesseract.TESSERACTS.get(tile.owner);
        if (channels == null) {
            TileManaTesseract.TESSERACTS.put(tile.owner, channels = (Int2ObjectMap<List<TileManaTesseract>>)new Int2ObjectArrayMap());
        }
        List<TileManaTesseract> l = (List<TileManaTesseract>)channels.get(tile.channel);
        if (l == null) {
            channels.put(tile.channel, (Object)(l = new ArrayList<TileManaTesseract>()));
        }
        return l;
    }
    
    public void setOwner(final UUID owner) {
        this.owner = owner;
    }
    
    public void setLink(final int channel) {
        this.channel = channel;
    }
    
    public static int computeHash(final ItemStack stack) {
        return stack.func_77946_l().func_77979_a(1).serializeNBT().hashCode();
    }
    
    public void tick() {
        if (!ManaNetworkHandler.instance.isPoolIn((TileEntity)this) && !this.func_145837_r()) {
            ManaNetworkEvent.addPool((TileEntity)this);
            addTesseract(this);
        }
        if (this.atTickRate(20) && !this.field_145850_b.field_72995_K) {
            final List<TileManaTesseract> tesses = getTesseracts(this);
            TileManaTesseract t = null;
            tesses.removeIf(t -> t.func_145837_r());
            if (!tesses.isEmpty() && tesses.get(0) == this) {
                long mana = 0L;
                final int pools = tesses.size();
                final Iterator<TileManaTesseract> iterator = tesses.iterator();
                while (iterator.hasNext()) {
                    t = iterator.next();
                    mana += t.mana;
                }
                final int per = (int)(mana / pools);
                for (final TileManaTesseract t2 : tesses) {
                    if (t2.mana != (t2.mana = per)) {
                        t2.sendChangesToNearby();
                    }
                }
                this.mana += (int)(mana - per * pools);
            }
        }
    }
    
    public void writeNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("Mana", this.mana);
        nbt.func_74774_a("Color", (byte)this.color.func_176765_a());
        nbt.func_186854_a("Owner", this.owner);
        nbt.func_74768_a("Channel", this.channel);
    }
    
    public void readNBT(final NBTTagCompound nbt) {
        this.mana = nbt.func_74762_e("Mana");
        this.color = EnumDyeColor.func_176766_a((int)nbt.func_74771_c("Color"));
        this.owner = nbt.func_186857_a("Owner");
        this.channel = nbt.func_74762_e("Channel");
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        ManaNetworkEvent.removePool((TileEntity)this);
        removeTesseract(this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        ManaNetworkEvent.removePool((TileEntity)this);
        removeTesseract(this);
    }
    
    public boolean isFull() {
        return this.mana >= 50000;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(this.mana + mana, 50000);
    }
    
    public boolean canRecieveManaFromBursts() {
        return this.mana < 50000;
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    public void attachSpark(final ISparkEntity entity) {
    }
    
    public ISparkEntity getAttachedSpark() {
        final List<Entity> sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            return (ISparkEntity)sparks.get(0);
        }
        return null;
    }
    
    public int getAvailableSpaceForMana() {
        return Math.max(0, 50000 - this.mana);
    }
    
    public boolean areIncomingTranfersDone() {
        return !this.canRecieveManaFromBursts();
    }
    
    public boolean isOutputtingPower() {
        return false;
    }
    
    public EnumDyeColor getColor() {
        return this.color;
    }
    
    public void setColor(final EnumDyeColor color) {
        this.color = color;
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 11);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        HUDHandler.drawSimpleManaHUD(4521796, this.getLastKnownMana(), 50000, BlocksBA.MANA_TESSERACT.func_149732_F(), res);
        final int x = res.func_78326_a() / 2 - 11;
        final int y = res.func_78328_b() / 2 + 30;
        final String str = "Channel: " + Integer.toString(this.channel, 36);
        mc.field_71466_p.func_175065_a(str, (float)(x - mc.field_71466_p.func_78256_a(str) / 2), (float)y, 16777215, true);
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
    }
    
    public int getLastKnownMana() {
        return this.lastKnownMana;
    }
    
    public void setLastKnownMana(final int mana) {
        this.lastKnownMana = mana;
    }
    
    public BlockPos pos() {
        return this.func_174877_v();
    }
    
    static {
        TESSERACTS = new HashMap<UUID, Int2ObjectMap<List<TileManaTesseract>>>();
    }
}
