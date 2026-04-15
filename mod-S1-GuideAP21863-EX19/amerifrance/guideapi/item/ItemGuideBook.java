// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.item;

import javax.annotation.Nullable;
import amerifrance.guideapi.api.util.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.text.translation.I18n;
import com.google.common.base.Strings;
import java.util.Iterator;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.IGuideLinked;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import amerifrance.guideapi.api.GuideAPI;
import amerifrance.guideapi.GuideMod;
import net.minecraft.util.EnumActionResult;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import amerifrance.guideapi.api.BookEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IGuideItem;
import net.minecraft.item.Item;

public class ItemGuideBook extends Item implements IGuideItem
{
    @Nonnull
    private final Book book;
    
    public ItemGuideBook(@Nonnull final Book book) {
        this.book = book;
        this.func_77625_d(1);
        this.func_77637_a(book.getCreativeTab());
        this.func_77655_b("guideapi.book." + book.getRegistryName().func_110624_b() + "." + book.getRegistryName().func_110623_a());
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack heldStack = player.func_184586_b(hand);
        final BookEvent.Open event = new BookEvent.Open(this.book, heldStack, player);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            player.func_146105_b(event.getCanceledText(), true);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)heldStack);
        }
        player.openGui((Object)GuideMod.INSTANCE, GuideAPI.getIndexedBooks().indexOf(this.book), world, hand.ordinal(), 0, 0);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)heldStack);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!world.field_72995_K || !player.func_70093_af()) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() instanceof IGuideLinked) {
            final IGuideLinked guideLinked = (IGuideLinked)state.func_177230_c();
            final ResourceLocation entryKey = guideLinked.getLinkedEntry(world, pos, player, stack);
            if (entryKey == null) {
                return EnumActionResult.FAIL;
            }
            for (final CategoryAbstract category : this.book.getCategoryList()) {
                if (category.entries.containsKey(entryKey)) {
                    GuideMod.PROXY.openEntry(this.book, category, category.entries.get(entryKey), player, stack);
                    return EnumActionResult.SUCCESS;
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public String func_77653_i(final ItemStack stack) {
        return Strings.isNullOrEmpty(this.book.getItemName()) ? super.func_77653_i(stack) : I18n.func_74838_a(this.getBook(stack).getItemName());
    }
    
    public void func_77624_a(final ItemStack stack, final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        if (!Strings.isNullOrEmpty(this.book.getAuthor())) {
            tooltip.add(TextHelper.localizeEffect(this.book.getAuthor(), new Object[0]));
        }
        if (!Strings.isNullOrEmpty(this.book.getAuthor()) && advanced == ITooltipFlag.TooltipFlags.ADVANCED) {
            tooltip.add(this.book.getRegistryName().toString());
        }
    }
    
    @Nullable
    public String getCreatorModId(final ItemStack stack) {
        return this.book.getRegistryName().func_110624_b();
    }
    
    public Book getBook(final ItemStack stack) {
        return this.book;
    }
}
