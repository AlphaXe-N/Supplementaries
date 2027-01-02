
package net.alphaxe.supplementaries.block.entity.custom;

import net.alphaxe.supplementaries.block.entity.ModBlockEntities;
import net.alphaxe.supplementaries.entity.dragon.DragonBreed;
import net.alphaxe.supplementaries.entity.dragon.egg.habitats.Habitat;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.storage.ReadView;
import net.minecraft.storage.WriteView;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

import java.util.HashMap;
import java.util.Map;

public class HatchableEggBlockEntity extends BlockEntity {

    public static final String NBT_BREED = "Breed";
    public static final String NBT_NAME = "CustomName";

    public static final int MIN_HABITAT_POINTS = 2;
    public static final int BREED_TRANSITION_TIME = 200;

    private Identifier breedId;
    private String customName;

    private final TransitionHandler transition = new TransitionHandler();

    public HatchableEggBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.HATCHABLE_EGG_BE, pos, state);
    }

    @Override
    protected void writeData(WriteView view) {
        super.writeData(view);

        if (breedId != null) {
            view.putString(NBT_BREED, breedId.toString());
        }

        if (customName != null) {
            view.putString(NBT_NAME, customName);
        }

        transition.write(view);
    }


    public void updateHabitat() {
        if (world == null || world.isClient()) {
            return;
        }

        Map<Identifier, DragonBreed> availableBreeds = new HashMap<>();

        var registry = DragonBreed.registry(world.getRegistryManager());

        for (Identifier id : registry.getIds()) {
            DragonBreed breed = registry.get(id);

            if (breed != null) {
                availableBreeds.put(id, breed);
            }
        }

        updateHabitat(availableBreeds);
    }


    public void updateHabitat(Map<Identifier, DragonBreed> availableBreeds) {
        if (world == null || world.isClient()) {
            return;
        }

        Identifier winningBreed = null;
        int highestPoints = MIN_HABITAT_POINTS;

        for (Map.Entry<Identifier, DragonBreed> entry : availableBreeds.entrySet()) {
            int points = 0;

            for (Habitat habitat : entry.getValue().habitats()) {
                points += habitat.getHabitatPoints(world, pos);
            }

            if (points > highestPoints) {
                highestPoints = points;
                winningBreed = entry.getKey();
            }
        }

        if (winningBreed != null && !winningBreed.equals(breedId)) {
            transition.begin(winningBreed);
        }
    }

    @Override
    protected void readData(ReadView view) {
        super.readData(view);

        breedId = Identifier.tryParse(view.getString(NBT_BREED, ""));

        String name = view.getString(NBT_NAME, "");
        customName = name.isEmpty() ? null : name;

        transition.read(view);
    }

    public Identifier getBreedId() {
        return breedId;
    }

    public void setBreedId(Identifier breedId) {
        this.breedId = breedId;
        markDirty();
    }

    public boolean hasBreed() {
        return breedId != null;
    }

    public String getCustomName() {
        return customName;
    }

    public void setCustomName(String name) {
        customName = name;
        markDirty();
    }

    public TransitionHandler getTransition() {
        return transition;
    }

    public void tickTransition() {
        transition.tick();
    }

    private void notifyUpdate() {
        markDirty();

        if (world != null) {
            world.updateListeners(
                    pos,
                    getCachedState(),
                    getCachedState(),
                    Block.NOTIFY_ALL
            );
        }
    }

    public class TransitionHandler {

        private static final String NBT_TRANSITION_BREED = "TransitionBreed";
        private static final String NBT_TRANSITION_TIME = "TransitionTime";

        private Identifier transitioningBreedId;
        private int transitionTime;

        public void begin(Identifier targetBreed) {
            if (targetBreed == null || targetBreed.equals(breedId)) {
                return;
            }

            transitioningBreedId = targetBreed;
            transitionTime = BREED_TRANSITION_TIME;
            notifyUpdate();
        }

        public void tick() {
            if (!isRunning()) {
                return;
            }

            if (world == null || world.isClient()) {
                return;
            }

            transitionTime--;

            if (transitionTime <= 0) {
                breedId = transitioningBreedId;
                transitioningBreedId = null;
                transitionTime = 0;
            }

            notifyUpdate();
        }

        public boolean isRunning() {
            return transitionTime > 0 && transitioningBreedId != null;
        }

        public boolean isTransitioningTo(Identifier breed) {
            return transitioningBreedId != null
                    && transitioningBreedId.equals(breed);
        }

        public Identifier getTransitioningBreedId() {
            return transitioningBreedId;
        }

        public int getTransitionTime() {
            return transitionTime;
        }

        private void write(WriteView view) {
            if (isRunning()) {
                view.putString(
                        NBT_TRANSITION_BREED,
                        transitioningBreedId.toString()
                );

                view.putInt(NBT_TRANSITION_TIME, transitionTime);
            }
        }

        private void read(ReadView view) {
            transitioningBreedId = Identifier.tryParse(
                    view.getString(NBT_TRANSITION_BREED, "")
            );

            transitionTime = view.getInt(NBT_TRANSITION_TIME, 0);

            if (transitioningBreedId == null || transitionTime <= 0) {
                transitioningBreedId = null;
                transitionTime = 0;
            }
        }
    }
}
