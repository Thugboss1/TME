// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.Explosion;
import WayofTime.bloodmagic.ritual.imperfect.ImperfectRitual;
import WayofTime.bloodmagic.ritual.Ritual;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.RitualEvent;
import WayofTime.bloodmagic.ritual.imperfect.IImperfectRitualStone;
import WayofTime.bloodmagic.tile.TileImperfectRitualStone;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.util.helper.RitualHelper;
import WayofTime.bloodmagic.iface.IBindable;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import amerifrance.guideapi.api.IGuideLinked;
import WayofTime.bloodmagic.block.enums.EnumRitualController;
import WayofTime.bloodmagic.block.base.BlockEnum;

public class BlockRitualController extends BlockEnum<EnumRitualController> implements IGuideLinked
{
    public BlockRitualController() {
        super(Material.field_151576_e, EnumRitualController.class);
        this.func_149663_c("bloodmagic.stone.ritual.");
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149672_a(SoundType.field_185851_d);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack heldItem = player.func_184586_b(hand);
        final TileEntity tile = world.func_175625_s(pos);
        if (state.func_177229_b((IProperty)this.getProperty()) != EnumRitualController.IMPERFECT && tile instanceof TileMasterRitualStone) {
            if (heldItem.func_77973_b() == RegistrarBloodMagicItems.ACTIVATION_CRYSTAL) {
                if (((IBindable)heldItem.func_77973_b()).getBinding(heldItem) == null) {
                    return false;
                }
                final String key = RitualHelper.getValidRitual(world, pos);
                if (!key.isEmpty()) {
                    final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(key);
                    if (ritual != null) {
                        final EnumFacing direction = RitualHelper.getDirectionOfRitual(world, pos, ritual);
                        if (direction != null && RitualHelper.checkValidRitual(world, pos, ritual, direction)) {
                            if (((TileMasterRitualStone)tile).activateRitual(heldItem, player, BloodMagic.RITUAL_MANAGER.getRitual(key))) {
                                ((TileMasterRitualStone)tile).setDirection(direction);
                                if (state.func_177229_b((IProperty)this.getProperty()) == EnumRitualController.INVERTED) {
                                    ((TileMasterRitualStone)tile).setInverted(true);
                                }
                            }
                        }
                        else {
                            player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.notValid", new Object[0]), true);
                        }
                    }
                    else {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.notValid", new Object[0]), true);
                    }
                }
                else {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.ritual.notValid", new Object[0]), true);
                }
            }
        }
        else if (state.func_177229_b((IProperty)this.getProperty()) == EnumRitualController.IMPERFECT && tile instanceof TileImperfectRitualStone) {
            final IBlockState ritualBlock = world.func_180495_p(pos.func_177984_a());
            final ImperfectRitual ritual2 = BloodMagic.RITUAL_MANAGER.getImperfectRitual(ritualBlock);
            if (ritual2 == null) {
                return false;
            }
            final RitualEvent.ImperfectRitualActivatedEvent event = new RitualEvent.ImperfectRitualActivatedEvent((IImperfectRitualStone)tile, player, ritual2);
            return !MinecraftForge.EVENT_BUS.post((Event)event) && ((TileImperfectRitualStone)tile).performRitual(world, pos, ritual2, player);
        }
        return false;
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (this.func_176201_c(state) == 0 && tile instanceof TileMasterRitualStone) {
            ((TileMasterRitualStone)tile).stopRitual(Ritual.BreakType.BREAK_MRS);
        }
    }
    
    public void func_180652_a(final World world, final BlockPos pos, final Explosion explosion) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMasterRitualStone) {
            ((TileMasterRitualStone)tile).stopRitual(Ritual.BreakType.EXPLOSION);
        }
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (state.func_177229_b((IProperty)this.getProperty()) != EnumRitualController.IMPERFECT) ? new TileMasterRitualStone() : new TileImperfectRitualStone();
    }
    
    @Nullable
    public ResourceLocation getLinkedEntry(final World world, final BlockPos pos, final EntityPlayer player, final ItemStack stack) {
        final IBlockState state = world.func_180495_p(pos);
        if (!((EnumRitualController)state.func_177229_b((IProperty)this.getProperty())).equals(EnumRitualController.MASTER)) {
            if (((EnumRitualController)state.func_177229_b((IProperty)this.getProperty())).equals(EnumRitualController.IMPERFECT)) {
                final ImperfectRitual imperfectRitual = BloodMagic.RITUAL_MANAGER.getImperfectRitual(world.func_180495_p(pos.func_177984_a()));
                if (imperfectRitual != null) {
                    return new ResourceLocation("bloodmagic", "ritual_" + imperfectRitual.getName());
                }
            }
            return null;
        }
        final TileMasterRitualStone mrs = (TileMasterRitualStone)world.func_175625_s(pos);
        if (mrs == null || mrs.getCurrentRitual() == null) {
            return null;
        }
        return new ResourceLocation("bloodmagic", "ritual_" + mrs.getCurrentRitual().getName());
    }
}
