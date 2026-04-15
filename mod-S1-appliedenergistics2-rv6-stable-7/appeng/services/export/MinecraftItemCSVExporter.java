// 
// Decompiled by Procyon v0.6.0
// 

package appeng.services.export;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.NonNullList;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.io.IOException;
import appeng.core.AELog;
import org.apache.commons.io.FileUtils;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.io.FileOutputStream;
import com.google.common.base.Joiner;
import com.google.common.base.Function;
import java.util.List;
import com.google.common.collect.Lists;
import com.google.common.base.Preconditions;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistry;
import javax.annotation.Nonnull;
import java.io.File;

final class MinecraftItemCSVExporter implements Exporter
{
    private static final String ITEM_CSV_FILE_NAME = "items.csv";
    private static final String MINIMAL_HEADER = "Mod:Item:MetaData, Localized Name";
    private static final String VERBOSE_HEADER = "Mod:Item:MetaData, Localized Name, Unlocalized Name, Is Block?, Class Name";
    private static final String EXPORT_SUCCESSFUL_MESSAGE = "Exported successfully %d items into %s";
    private static final String EXPORT_UNSUCCESSFUL_MESSAGE = "Exporting was unsuccessful.";
    @Nonnull
    private final File exportDirectory;
    @Nonnull
    private final IForgeRegistry<Item> itemRegistry;
    @Nonnull
    private final ExportMode mode;
    
    MinecraftItemCSVExporter(@Nonnull final File exportDirectory, @Nonnull final IForgeRegistry<Item> itemRegistry, @Nonnull final ExportMode mode) {
        this.exportDirectory = (File)Preconditions.checkNotNull((Object)exportDirectory);
        Preconditions.checkArgument(!exportDirectory.isFile());
        this.itemRegistry = (IForgeRegistry<Item>)Preconditions.checkNotNull((Object)itemRegistry);
        this.mode = (ExportMode)Preconditions.checkNotNull((Object)mode);
    }
    
    @Override
    public void export() {
        final Iterable<Item> items = (Iterable<Item>)this.itemRegistry;
        final List<Item> itemList = Lists.newArrayList((Iterable)items);
        final List<String> lines = Lists.transform((List)itemList, (Function)new ItemRowExtractFunction(this.itemRegistry, this.mode));
        final Joiner newLineJoiner = Joiner.on('\n');
        final Joiner newLineJoinerIgnoringNull = newLineJoiner.skipNulls();
        final String joined = newLineJoinerIgnoringNull.join((Iterable)lines);
        final File file = new File(this.exportDirectory, "items.csv");
        try (final Writer writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), Charset.forName("UTF-8")))) {
            FileUtils.forceMkdir(this.exportDirectory);
            final String header = (this.mode == ExportMode.MINIMAL) ? "Mod:Item:MetaData, Localized Name" : "Mod:Item:MetaData, Localized Name, Unlocalized Name, Is Block?, Class Name";
            writer.write(header);
            writer.write("\n");
            writer.write(joined);
            writer.flush();
            AELog.info("Exported successfully %d items into %s", lines.size(), "items.csv");
        }
        catch (final IOException e) {
            AELog.warn("Exporting was unsuccessful.", new Object[0]);
            AELog.debug(e);
        }
    }
    
    private static final class TypeExtractFunction implements Function<ItemStack, String>
    {
        private static final String EXTRACTING_NULL_MESSAGE = "extracting type null";
        private static final String EXTRACTING_ITEM_MESSAGE = "extracting type %s:%d";
        @Nonnull
        private final String itemName;
        @Nonnull
        private final ExportMode mode;
        
        private TypeExtractFunction(@Nonnull final String itemName, @Nonnull final ExportMode mode) {
            this.itemName = (String)Preconditions.checkNotNull((Object)itemName);
            Preconditions.checkArgument(!itemName.isEmpty());
            this.mode = (ExportMode)Preconditions.checkNotNull((Object)mode);
        }
        
        @Nullable
        public String apply(@Nullable final ItemStack input) {
            if (input == null) {
                AELog.debug("extracting type null", new Object[0]);
                return null;
            }
            AELog.debug("extracting type %s:%d", input.func_82833_r(), input.func_77952_i());
            final List<String> joinedBlockAttributes = Lists.newArrayListWithCapacity(5);
            final int meta = input.func_77952_i();
            final String metaName = this.itemName + ':' + meta;
            final String localization = input.func_82833_r();
            joinedBlockAttributes.add(metaName);
            joinedBlockAttributes.add(localization);
            if (this.mode == ExportMode.VERBOSE) {
                final Item item = input.func_77973_b();
                final String unlocalizedItem = input.func_77977_a();
                final Block block = Block.func_149634_a(item);
                final boolean isBlock = block != Blocks.field_150350_a && !block.equals(Blocks.field_150350_a);
                final Class<? extends ItemStack> stackClass = input.getClass();
                final String stackClassName = stackClass.getName();
                joinedBlockAttributes.add(unlocalizedItem);
                joinedBlockAttributes.add(Boolean.toString(isBlock));
                joinedBlockAttributes.add(stackClassName);
            }
            final Joiner csvJoiner = Joiner.on(", ");
            final Joiner csvJoinerIgnoringNulls = csvJoiner.skipNulls();
            return csvJoinerIgnoringNulls.join((Iterable)joinedBlockAttributes);
        }
    }
    
    private static final class ItemRowExtractFunction implements Function<Item, String>
    {
        private static final String LOCALIZATION_NAME_EXTENSION = ".name";
        private static final String EXPORTING_NOTHING_MESSAGE = "Exporting nothing";
        private static final String EXPORTING_SUBTYPES_MESSAGE = "Exporting input %s with subtypes: %b";
        private static final String EXPORTING_SUBTYPES_FAILED_MESSAGE = "Could not export subtypes of: %s";
        @Nonnull
        private final IForgeRegistry<Item> itemRegistry;
        @Nonnull
        private final ExportMode mode;
        
        ItemRowExtractFunction(@Nonnull final IForgeRegistry<Item> itemRegistry, @Nonnull final ExportMode mode) {
            this.itemRegistry = (IForgeRegistry<Item>)Preconditions.checkNotNull((Object)itemRegistry);
            this.mode = (ExportMode)Preconditions.checkNotNull((Object)mode);
        }
        
        @Nullable
        public String apply(@Nullable final Item input) {
            if (input == null) {
                AELog.debug("Exporting nothing", new Object[0]);
                return null;
            }
            AELog.debug("Exporting input %s with subtypes: %b", input.func_77658_a(), input.func_77614_k());
            final String itemName = ForgeRegistries.ITEMS.getKey((IForgeRegistryEntry)input).toString();
            final boolean hasSubtypes = input.func_77614_k();
            if (!hasSubtypes) {
                final List<String> joinedBlockAttributes = Lists.newArrayListWithCapacity(5);
                final String unlocalizedItem = input.func_77658_a();
                final String localization = I18n.func_74838_a(unlocalizedItem + ".name");
                joinedBlockAttributes.add(itemName);
                joinedBlockAttributes.add(localization);
                if (this.mode == ExportMode.VERBOSE) {
                    final Block block = Block.func_149634_a(input);
                    final boolean isBlock = block != Blocks.field_150350_a && !block.equals(Blocks.field_150350_a);
                    final Class<? extends Item> itemClass = input.getClass();
                    final String itemClassName = itemClass.getName();
                    joinedBlockAttributes.add(unlocalizedItem);
                    joinedBlockAttributes.add(Boolean.toString(isBlock));
                    joinedBlockAttributes.add(itemClassName);
                }
                final Joiner csvJoiner = Joiner.on(", ");
                final Joiner csvJoinerIgnoringNulls = csvJoiner.skipNulls();
                return csvJoinerIgnoringNulls.join((Iterable)joinedBlockAttributes);
            }
            final CreativeTabs creativeTab = input.func_77640_w();
            final NonNullList<ItemStack> stacks = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            try {
                input.func_150895_a(creativeTab, (NonNullList)stacks);
            }
            catch (final Exception ignored) {
                AELog.warn("Could not export subtypes of: %s", input.func_77658_a());
                AELog.debug(ignored);
                return null;
            }
            if (stacks.isEmpty()) {
                return null;
            }
            final Joiner newLineJoiner = Joiner.on('\n');
            final Joiner typeJoiner = newLineJoiner.skipNulls();
            final List<String> transformedTypes = Lists.transform((List)stacks, (Function)new TypeExtractFunction(itemName, this.mode));
            return typeJoiner.join((Iterable)transformedTypes);
        }
    }
}
