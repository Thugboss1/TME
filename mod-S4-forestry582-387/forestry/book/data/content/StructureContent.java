// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.data.content;

import forestry.book.data.structure.BlockData;
import forestry.book.gui.elements.MultiblockElement;
import forestry.api.gui.IGuiElement;
import forestry.api.gui.IGuiElementFactory;
import forestry.api.gui.IElementGroup;
import net.minecraft.client.resources.IResource;
import java.io.Closeable;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import forestry.core.utils.Log;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import forestry.book.BookLoader;
import forestry.book.data.structure.StructureData;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.book.BookContent;

@SideOnly(Side.CLIENT)
public class StructureContent extends BookContent
{
    @Nullable
    private String structureFile;
    private transient StructureData structureData;
    
    public StructureContent() {
        this.structureFile = null;
    }
    
    @Nullable
    @Override
    public Class getDataClass() {
        return null;
    }
    
    @Override
    public void onDeserialization() {
        if (this.structureFile == null || this.structureFile.isEmpty()) {
            return;
        }
        final IResource resource = BookLoader.getResource(this.structureFile);
        if (resource == null) {
            return;
        }
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(resource.func_110527_b(), StandardCharsets.UTF_8))) {
            this.structureData = (StructureData)BookLoader.GSON.fromJson((Reader)reader, (Class)StructureData.class);
        }
        catch (final IOException e) {
            Log.error("Failed to load structure file {}.{}", this.structureFile, e);
        }
        finally {
            IOUtils.closeQuietly((Closeable)resource);
        }
    }
    
    @Override
    public boolean addElements(final IElementGroup page, final IGuiElementFactory factory, @Nullable final BookContent previous, @Nullable final IGuiElement previousElement, final int pageHeight) {
        if (this.structureFile == null) {
            return false;
        }
        final int offset = 0;
        final int structureSizeX = page.getWidth();
        final int structureSizeY = 145;
        final int[] size = this.structureData.size;
        final BlockData[] structure = this.structureData.structure;
        if (size.length == 3 && structure.length > 0) {
            final MultiblockElement elementStructure = new MultiblockElement(offset, 0, structureSizeX, structureSizeY, size, structure);
            page.add(elementStructure);
        }
        return true;
    }
}
