// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail;

import java.util.ArrayList;
import forestry.mail.items.ItemLetter;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import forestry.api.mail.ILetter;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class LetterProperties
{
    @SideOnly(Side.CLIENT)
    private static ModelResourceLocation[][] models;
    
    public static ItemStack createStampedLetterStack(final ILetter letter) {
        final Size size = getSize(letter);
        final int meta = encodeMeta(State.STAMPED, size);
        return new ItemStack((Item)ModuleMail.getItems().letters, 1, meta);
    }
    
    public static void closeLetter(final ItemStack parent, final ILetter letter) {
        State state = getState(parent.func_77952_i());
        Size size = getSize(parent.func_77952_i());
        switch (state) {
            case OPENED: {
                if (letter.countAttachments() <= 0) {
                    state = State.EMPTIED;
                    break;
                }
                break;
            }
            case FRESH:
            case STAMPED: {
                if (letter.isMailable() && letter.isPostPaid()) {
                    state = State.STAMPED;
                }
                else {
                    state = State.FRESH;
                }
                size = getSize(letter);
                break;
            }
        }
        final int meta = encodeMeta(state, size);
        parent.func_77964_b(meta);
        letter.writeToNBT(parent.func_77978_p());
    }
    
    public static void openLetter(final ItemStack parent) {
        final int oldMeta = parent.func_77952_i();
        final State state = getState(oldMeta);
        if (state == State.FRESH || state == State.STAMPED) {
            final Size size = getSize(oldMeta);
            final int newMeta = encodeMeta(State.OPENED, size);
            parent.func_77964_b(newMeta);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerModel(final Item item, final IModelManager manager) {
        LetterProperties.models = new ModelResourceLocation[3][4];
        for (int i = 0; i < 3; ++i) {
            LetterProperties.models[i][0] = new ModelResourceLocation("forestry:mail/letter." + i + ".fresh", "inventory");
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:mail/letter." + i + ".fresh") });
            LetterProperties.models[i][1] = new ModelResourceLocation("forestry:mail/letter." + i + ".stamped", "inventory");
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:mail/letter." + i + ".stamped") });
            LetterProperties.models[i][2] = new ModelResourceLocation("forestry:mail/letter." + i + ".opened", "inventory");
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:mail/letter." + i + ".opened") });
            LetterProperties.models[i][3] = new ModelResourceLocation("forestry:mail/letter." + i + ".emptied", "inventory");
            ModelBakery.registerItemVariants(item, new ResourceLocation[] { new ResourceLocation("forestry:mail/letter." + i + ".emptied") });
        }
        manager.registerItemModel(item, (ItemMeshDefinition)new LetterMeshDefinition());
    }
    
    public static void getSubItems(final Item item, final CreativeTabs tab, final List<ItemStack> list) {
        final int meta = encodeMeta(State.FRESH, Size.EMPTY);
        final ItemStack letter = new ItemStack(item, 1, meta);
        list.add(letter);
    }
    
    public static List<ItemStack> getEmptiedLetters(final ItemLetter item) {
        final List<ItemStack> openedLetters = new ArrayList<ItemStack>();
        for (final Size size : Size.values()) {
            final int meta = encodeMeta(State.EMPTIED, size);
            final ItemStack letter = new ItemStack((Item)item, 1, meta);
            openedLetters.add(letter);
        }
        return openedLetters;
    }
    
    private static State getState(final int meta) {
        int ordinal = meta & 0xF;
        final State[] values = State.values();
        if (ordinal >= values.length) {
            ordinal = 0;
        }
        return values[ordinal];
    }
    
    private static Size getSize(final int meta) {
        int ordinal = meta >> 4;
        final Size[] values = Size.values();
        if (ordinal >= values.length) {
            ordinal = 0;
        }
        return values[ordinal];
    }
    
    private static int encodeMeta(final State state, final Size size) {
        int meta = size.ordinal() << 4;
        meta |= state.ordinal();
        return meta;
    }
    
    private static Size getSize(final ILetter letter) {
        final int count = letter.countAttachments();
        if (count > 5) {
            return Size.BIG;
        }
        if (count > 1) {
            return Size.SMALL;
        }
        return Size.EMPTY;
    }
    
    private enum State
    {
        FRESH, 
        STAMPED, 
        OPENED, 
        EMPTIED;
    }
    
    private enum Size
    {
        EMPTY, 
        SMALL, 
        BIG;
    }
    
    @SideOnly(Side.CLIENT)
    private static class LetterMeshDefinition implements ItemMeshDefinition
    {
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            final int damage = stack.func_77952_i();
            final State state = getState(damage);
            final Size size = getSize(damage);
            return LetterProperties.models[size.ordinal()][state.ordinal()];
        }
    }
}
