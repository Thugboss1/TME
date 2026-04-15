// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.tools.powered;

import appeng.api.storage.data.IAEStack;
import appeng.api.config.FuzzyMode;
import appeng.items.contents.CellConfig;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.block.state.IBlockState;
import appeng.core.features.AEFeature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AEColor;
import appeng.tile.misc.TilePaint;
import net.minecraft.world.IBlockAccess;
import appeng.api.util.DimensionalCoord;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.passive.EntitySheep;
import appeng.hooks.TickHandler;
import appeng.core.AELog;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketMatterCannon;
import appeng.core.AppEng;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import appeng.util.LookDirection;
import appeng.api.storage.data.IItemList;
import appeng.items.misc.ItemPaintBall;
import appeng.api.networking.security.IActionSource;
import appeng.api.networking.security.IActionHost;
import appeng.me.helpers.PlayerSource;
import appeng.api.config.Actionable;
import net.minecraft.util.EnumActionResult;
import appeng.core.localization.PlayerMessages;
import appeng.util.Platform;
import appeng.api.config.Upgrades;
import appeng.items.contents.CellUpgrades;
import net.minecraft.util.ActionResult;
import javax.annotation.Nullable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.api.storage.ICellInventoryHandler;
import appeng.api.storage.ISaveProvider;
import appeng.api.storage.IStorageChannel;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import appeng.core.AEConfig;
import appeng.api.storage.data.IAEItemStack;
import appeng.api.implementations.items.IStorageCell;
import appeng.items.tools.powered.powersink.AEBasePoweredItem;

public class ToolMatterCannon extends AEBasePoweredItem implements IStorageCell<IAEItemStack>
{
    public ToolMatterCannon() {
        super(AEConfig.instance().getMatterCannonBattery());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        super.addCheckedInformation(stack, world, lines, advancedTooltips);
        final ICellInventoryHandler<IAEItemStack> cdi = AEApi.instance().registries().cell().getCellInventory(stack, null, (IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
        AEApi.instance().client().addCellInformation(cdi, lines);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World w, final EntityPlayer p, @Nullable final EnumHand hand) {
        if (this.getAECurrentPower(p.func_184586_b(hand)) > 1600.0) {
            int shots = 1;
            final CellUpgrades cu = (CellUpgrades)this.getUpgradesInventory(p.func_184586_b(hand));
            if (cu != null) {
                shots += cu.getInstalledUpgrades(Upgrades.SPEED);
            }
            final ICellInventoryHandler<IAEItemStack> inv = AEApi.instance().registries().cell().getCellInventory(p.func_184586_b(hand), null, (IStorageChannel<IAEItemStack>)AEApi.instance().storage().getStorageChannel((Class<IStorageChannel<T>>)IItemStorageChannel.class));
            if (inv != null) {
                final IItemList<IAEItemStack> itemList = inv.getAvailableItems(AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class).createList());
                final IAEItemStack req = itemList.getFirstItem();
                if (!(req instanceof IAEItemStack)) {
                    if (Platform.isServer()) {
                        p.func_145747_a(PlayerMessages.AmmoDepleted.get());
                    }
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
                }
                shots = Math.min(shots, (int)req.getStackSize());
                for (int sh = 0; sh < shots; ++sh) {
                    IAEItemStack aeAmmo = req.copy();
                    this.extractAEPower(p.func_184586_b(hand), 1600.0, Actionable.MODULATE);
                    if (Platform.isClient()) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
                    }
                    aeAmmo.setStackSize(1L);
                    final ItemStack ammo = aeAmmo.createItemStack();
                    if (ammo == null) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
                    }
                    aeAmmo = inv.extractItems(aeAmmo, Actionable.MODULATE, new PlayerSource(p, null));
                    if (aeAmmo == null) {
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
                    }
                    final LookDirection dir = Platform.getPlayerRay(p, p.func_70047_e());
                    final Vec3d Vec3d = dir.getA();
                    final Vec3d Vec3d2 = dir.getB();
                    final Vec3d direction = Vec3d2.func_178788_d(Vec3d);
                    direction.func_72432_b();
                    final double d0 = Vec3d.field_72450_a;
                    final double d2 = Vec3d.field_72448_b;
                    final double d3 = Vec3d.field_72449_c;
                    final float penetration = AEApi.instance().registries().matterCannon().getPenetration(ammo);
                    if (penetration <= 0.0f) {
                        final ItemStack type = aeAmmo.asItemStackRepresentation();
                        if (type.func_77973_b() instanceof ItemPaintBall) {
                            this.shootPaintBalls(type, w, p, Vec3d, Vec3d2, direction, d0, d2, d3);
                        }
                        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)p.func_184586_b(hand));
                    }
                    this.standardAmmo(penetration, w, p, Vec3d, Vec3d2, direction, d0, d2, d3);
                }
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)p.func_184586_b(hand));
    }
    
    private void shootPaintBalls(final ItemStack type, final World w, final EntityPlayer p, final Vec3d Vec3d, final Vec3d Vec3d1, final Vec3d direction, final double d0, final double d1, final double d2) {
        final AxisAlignedBB bb = new AxisAlignedBB(Math.min(Vec3d.field_72450_a, Vec3d1.field_72450_a), Math.min(Vec3d.field_72448_b, Vec3d1.field_72448_b), Math.min(Vec3d.field_72449_c, Vec3d1.field_72449_c), Math.max(Vec3d.field_72450_a, Vec3d1.field_72450_a), Math.max(Vec3d.field_72448_b, Vec3d1.field_72448_b), Math.max(Vec3d.field_72449_c, Vec3d1.field_72449_c)).func_72314_b(16.0, 16.0, 16.0);
        Entity entity = null;
        final List list = w.func_72839_b((Entity)p, bb);
        double closest = 9999999.0;
        for (int l = 0; l < list.size(); ++l) {
            final Entity entity2 = list.get(l);
            if (!entity2.field_70128_L && entity2 != p && !(entity2 instanceof EntityItem) && entity2.func_70089_S()) {
                if (!entity2.func_184215_y((Entity)p)) {
                    final float f1 = 0.3f;
                    final AxisAlignedBB boundingBox = entity2.func_174813_aQ().func_72314_b(0.30000001192092896, 0.30000001192092896, 0.30000001192092896);
                    final RayTraceResult RayTraceResult = boundingBox.func_72327_a(Vec3d, Vec3d1);
                    if (RayTraceResult != null) {
                        final double nd = Vec3d.func_72436_e(RayTraceResult.field_72307_f);
                        if (nd < closest) {
                            entity = entity2;
                            closest = nd;
                        }
                    }
                }
            }
        }
        RayTraceResult pos = w.func_72901_a(Vec3d, Vec3d1, false);
        final Vec3d vec = new Vec3d(d0, d1, d2);
        if (entity != null && pos != null && pos.field_72307_f.func_72436_e(vec) > closest) {
            pos = new RayTraceResult(entity);
        }
        else if (entity != null && pos == null) {
            pos = new RayTraceResult(entity);
        }
        try {
            AppEng.proxy.sendToAllNearExcept(null, d0, d1, d2, 128.0, w, new PacketMatterCannon(d0, d1, d2, (float)direction.field_72450_a, (float)direction.field_72448_b, (float)direction.field_72449_c, (byte)((pos == null) ? 32.0 : (pos.field_72307_f.func_72436_e(vec) + 1.0))));
        }
        catch (final Exception err) {
            AELog.debug(err);
        }
        if (pos != null && type != null && type.func_77973_b() instanceof ItemPaintBall) {
            final ItemPaintBall ipb = (ItemPaintBall)type.func_77973_b();
            final AEColor col = ipb.getColor(type);
            if (pos.field_72313_a == RayTraceResult.Type.ENTITY) {
                final int id = pos.field_72308_g.func_145782_y();
                final TickHandler.PlayerColor marker = new TickHandler.PlayerColor(id, col, 600);
                TickHandler.INSTANCE.getPlayerColors().put(id, marker);
                if (pos.field_72308_g instanceof EntitySheep) {
                    final EntitySheep sh = (EntitySheep)pos.field_72308_g;
                    sh.func_175512_b(col.dye);
                }
                pos.field_72308_g.func_70097_a(DamageSource.func_76365_a(p), 0.0f);
                NetworkHandler.instance().sendToAll(marker.getPacket());
            }
            else if (pos.field_72313_a == RayTraceResult.Type.BLOCK) {
                final EnumFacing side = pos.field_178784_b;
                final BlockPos hitPos = pos.func_178782_a().func_177972_a(side);
                if (!Platform.hasPermissions(new DimensionalCoord(w, hitPos), p)) {
                    return;
                }
                final Block whatsThere = w.func_180495_p(hitPos).func_177230_c();
                if (whatsThere.func_176200_f((IBlockAccess)w, hitPos) && w.func_175623_d(hitPos)) {
                    AEApi.instance().definitions().blocks().paint().maybeBlock().ifPresent(paintBlock -> w.func_180501_a(hitPos, paintBlock.func_176223_P(), 3));
                }
                final TileEntity te = w.func_175625_s(hitPos);
                if (te instanceof TilePaint) {
                    final Vec3d hp = pos.field_72307_f.func_178786_a((double)hitPos.func_177958_n(), (double)hitPos.func_177956_o(), (double)hitPos.func_177952_p());
                    ((TilePaint)te).addBlot(type, side.func_176734_d(), hp);
                }
            }
        }
    }
    
    private void standardAmmo(float penetration, final World w, final EntityPlayer p, final Vec3d Vec3d, final Vec3d Vec3d1, final Vec3d direction, final double d0, final double d1, final double d2) {
        boolean hasDestroyed = true;
        while (penetration > 0.0f && hasDestroyed) {
            hasDestroyed = false;
            final AxisAlignedBB bb = new AxisAlignedBB(Math.min(Vec3d.field_72450_a, Vec3d1.field_72450_a), Math.min(Vec3d.field_72448_b, Vec3d1.field_72448_b), Math.min(Vec3d.field_72449_c, Vec3d1.field_72449_c), Math.max(Vec3d.field_72450_a, Vec3d1.field_72450_a), Math.max(Vec3d.field_72448_b, Vec3d1.field_72448_b), Math.max(Vec3d.field_72449_c, Vec3d1.field_72449_c)).func_72314_b(16.0, 16.0, 16.0);
            Entity entity = null;
            final List list = w.func_72839_b((Entity)p, bb);
            double closest = 9999999.0;
            for (int l = 0; l < list.size(); ++l) {
                final Entity entity2 = list.get(l);
                if (!entity2.field_70128_L && entity2 != p && !(entity2 instanceof EntityItem) && entity2.func_70089_S()) {
                    if (!entity2.func_184215_y((Entity)p)) {
                        final float f1 = 0.3f;
                        final AxisAlignedBB boundingBox = entity2.func_174813_aQ().func_72314_b(0.30000001192092896, 0.30000001192092896, 0.30000001192092896);
                        final RayTraceResult RayTraceResult = boundingBox.func_72327_a(Vec3d, Vec3d1);
                        if (RayTraceResult != null) {
                            final double nd = Vec3d.func_72436_e(RayTraceResult.field_72307_f);
                            if (nd < closest) {
                                entity = entity2;
                                closest = nd;
                            }
                        }
                    }
                }
            }
            final Vec3d vec = new Vec3d(d0, d1, d2);
            RayTraceResult pos = w.func_72901_a(Vec3d, Vec3d1, true);
            if (entity != null && pos != null && pos.field_72307_f.func_72436_e(vec) > closest) {
                pos = new RayTraceResult(entity);
            }
            else if (entity != null && pos == null) {
                pos = new RayTraceResult(entity);
            }
            try {
                AppEng.proxy.sendToAllNearExcept(null, d0, d1, d2, 128.0, w, new PacketMatterCannon(d0, d1, d2, (float)direction.field_72450_a, (float)direction.field_72448_b, (float)direction.field_72449_c, (byte)((pos == null) ? 32.0 : (pos.field_72307_f.func_72436_e(vec) + 1.0))));
            }
            catch (final Exception err) {
                AELog.debug(err);
            }
            if (pos != null) {
                final DamageSource dmgSrc = DamageSource.func_76365_a(p);
                dmgSrc.field_76373_n = "matter_cannon";
                if (pos.field_72313_a == RayTraceResult.Type.ENTITY) {
                    final int dmg = (int)Math.ceil(penetration / 20.0f);
                    if (pos.field_72308_g instanceof EntityLivingBase) {
                        final EntityLivingBase el = (EntityLivingBase)pos.field_72308_g;
                        penetration -= dmg;
                        el.func_70653_a((Entity)p, 0.0f, -direction.field_72450_a, -direction.field_72449_c);
                        el.func_70097_a(dmgSrc, (float)dmg);
                        if (el.func_70089_S()) {
                            continue;
                        }
                        hasDestroyed = true;
                    }
                    else if (pos.field_72308_g instanceof EntityItem) {
                        hasDestroyed = true;
                        pos.field_72308_g.func_70106_y();
                    }
                    else {
                        if (!pos.field_72308_g.func_70097_a(dmgSrc, (float)dmg)) {
                            continue;
                        }
                        hasDestroyed = true;
                    }
                }
                else {
                    if (pos.field_72313_a != RayTraceResult.Type.BLOCK) {
                        continue;
                    }
                    if (!AEConfig.instance().isFeatureEnabled(AEFeature.MASS_CANNON_BLOCK_DAMAGE)) {
                        penetration = 0.0f;
                    }
                    else {
                        final IBlockState bs = w.func_180495_p(pos.func_178782_a());
                        final float hardness = bs.func_185887_b(w, pos.func_178782_a()) * 9.0f;
                        if (hardness < 0.0 || penetration <= hardness || !Platform.hasPermissions(new DimensionalCoord(w, pos.func_178782_a()), p)) {
                            continue;
                        }
                        hasDestroyed = true;
                        penetration -= hardness;
                        penetration *= (float)0.6;
                        w.func_175655_b(pos.func_178782_a(), true);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isEditable(final ItemStack is) {
        return true;
    }
    
    @Override
    public IItemHandler getUpgradesInventory(final ItemStack is) {
        return (IItemHandler)new CellUpgrades(is, 4);
    }
    
    @Override
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new CellConfig(is);
    }
    
    @Override
    public FuzzyMode getFuzzyMode(final ItemStack is) {
        final String fz = Platform.openNbtData(is).func_74779_i("FuzzyMode");
        try {
            return FuzzyMode.valueOf(fz);
        }
        catch (final Throwable t) {
            return FuzzyMode.IGNORE_ALL;
        }
    }
    
    @Override
    public void setFuzzyMode(final ItemStack is, final FuzzyMode fzMode) {
        Platform.openNbtData(is).func_74778_a("FuzzyMode", fzMode.name());
    }
    
    @Override
    public int getBytes(final ItemStack cellItem) {
        return 512;
    }
    
    @Override
    public int getBytesPerType(final ItemStack cellItem) {
        return 8;
    }
    
    @Override
    public int getTotalTypes(final ItemStack cellItem) {
        return 1;
    }
    
    @Override
    public boolean isBlackListed(final ItemStack cellItem, final IAEItemStack requestedAddition) {
        final float pen = AEApi.instance().registries().matterCannon().getPenetration(requestedAddition.createItemStack());
        return pen <= 0.0f && !(requestedAddition.getItem() instanceof ItemPaintBall);
    }
    
    @Override
    public boolean storableInStorageCell() {
        return true;
    }
    
    @Override
    public boolean isStorageCell(final ItemStack i) {
        return true;
    }
    
    @Override
    public double getIdleDrain() {
        return 0.5;
    }
    
    @Override
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
    }
}
