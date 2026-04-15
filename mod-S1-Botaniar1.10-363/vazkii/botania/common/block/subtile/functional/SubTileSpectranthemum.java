// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.RadiusDescriptor;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileSpectranthemum extends SubTileFunctional
{
    private static final String TAG_BIND_X = "bindX";
    private static final String TAG_BIND_Y = "bindY";
    private static final String TAG_BIND_Z = "bindZ";
    private static final int COST = 24;
    private static final int RANGE = 2;
    private static final int BIND_RANGE = 12;
    private static final String TAG_TELEPORTED = "Botania_TPd";
    private BlockPos bindPos;
    
    public SubTileSpectranthemum() {
        this.bindPos = new BlockPos(0, -1, 0);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.supertile.func_145831_w().field_72995_K && this.redstoneSignal == 0 && this.supertile.func_145831_w().func_175667_e(this.bindPos)) {
            final BlockPos pos = this.supertile.func_174877_v();
            boolean did = false;
            final List<EntityItem> items = this.supertile.func_145831_w().func_72872_a((Class)EntityItem.class, new AxisAlignedBB(pos.func_177982_a(-2, -2, -2), pos.func_177982_a(3, 3, 3)));
            final int slowdown = this.getSlowdownFactor();
            for (final EntityItem item : items) {
                if (item.field_70292_b >= 60 + slowdown && !item.field_70128_L) {
                    if (item.getEntityData().func_74767_n("Botania_TPd")) {
                        continue;
                    }
                    final ItemStack stack = item.func_92059_d();
                    if (stack.func_190926_b()) {
                        continue;
                    }
                    final Item sitem = stack.func_77973_b();
                    if (sitem instanceof IManaItem) {
                        continue;
                    }
                    final int cost = stack.func_190916_E() * 24;
                    if (this.mana < cost) {
                        continue;
                    }
                    spawnExplosionParticles((Entity)item, 10);
                    item.func_70107_b(this.bindPos.func_177958_n() + 0.5, this.bindPos.func_177956_o() + 1.5, this.bindPos.func_177952_p() + 0.5);
                    item.getEntityData().func_74757_a("Botania_TPd", true);
                    final EntityItem entityItem = item;
                    final EntityItem entityItem2 = item;
                    final EntityItem entityItem3 = item;
                    final double field_70159_w = 0.0;
                    entityItem3.field_70179_y = field_70159_w;
                    entityItem2.field_70181_x = field_70159_w;
                    entityItem.field_70159_w = field_70159_w;
                    spawnExplosionParticles((Entity)item, 10);
                    this.mana -= cost;
                    did = true;
                }
            }
            if (did) {
                this.sync();
            }
        }
    }
    
    static void spawnExplosionParticles(final Entity item, final int p) {
        PacketHandler.sendToNearby(item.field_70170_p, new BlockPos(item), (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.ITEM_SMOKE, item.field_70165_t, item.field_70163_u, item.field_70161_v, new int[] { item.func_145782_y(), p }));
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 2);
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        super.writeToPacketNBT(cmp);
        cmp.func_74768_a("bindX", this.bindPos.func_177958_n());
        cmp.func_74768_a("bindY", this.bindPos.func_177956_o());
        cmp.func_74768_a("bindZ", this.bindPos.func_177952_p());
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        super.readFromPacketNBT(cmp);
        this.bindPos = new BlockPos(cmp.func_74762_e("bindX"), cmp.func_74762_e("bindY"), cmp.func_74762_e("bindZ"));
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getColor() {
        return 10009855;
    }
    
    @Override
    public int getMaxMana() {
        return 16000;
    }
    
    @Override
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        final boolean bound = super.bindTo(player, wand, pos, side);
        if (!bound && !pos.equals((Object)this.bindPos) && pos.func_177951_i((Vec3i)this.supertile.func_174877_v()) <= 144.0 && !pos.equals((Object)this.supertile.func_174877_v())) {
            this.bindPos = pos;
            this.sync();
            return true;
        }
        return bound;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public BlockPos getBinding() {
        return (Minecraft.func_71410_x().field_71439_g.func_70093_af() && this.bindPos.func_177956_o() != -1) ? this.bindPos : super.getBinding();
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.spectranthemum;
    }
}
