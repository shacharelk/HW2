package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {


	private static final int INITIAL_CAPACITY = 100;

	private int numberOfItemsStored;

	private Collectible[] collectibleObjects;

	// TODO: add the fields:
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		collectibleObjects =  new Collectible[INITIAL_CAPACITY];
		numberOfItemsStored = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int objectsLength = collectibleObjects.length;
		if(objectsLength == numberOfItemsStored){
			Collectible[] doubledCollectibleObjects = new Collectible[objectsLength * 2];
			for(int i = 0; i < objectsLength; i++){
				doubledCollectibleObjects[i] = collectibleObjects[i];
			}
		collectibleObjects = doubledCollectibleObjects;
		}
		collectibleObjects[numberOfItemsStored] = collectible;
		numberOfItemsStored++;
	}

	@Override
	public float getTotalWeight() {
		float totalWeight = 0;
		for(int i = 0; i < numberOfItemsStored; i++){
			totalWeight += collectibleObjects[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return numberOfItemsStored;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibleObjects;
	}
}
