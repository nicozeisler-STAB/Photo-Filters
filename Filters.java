/* Nicolas Zeisler
 November 12, 2024 */
package photoFilters;
import javax.imageio.ImageIO; 
import java.awt.image.BufferedImage; 
import java.io.File; 
import java.io.IOException;
import java.util.Scanner;
///"Users/nicozeisler/eclipse-workspace/HonorsDataStructures/photoFilters/images/abstract_star_explosion.jpg"
public class Filters {
	//Main method to take input for directory and filename and select a filter(I think I should get some extra credit for all of the extra work)
	public static void main(String[] args) {
		//Scanner setup and take the directory and filename and photo or color filter
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter the filepath of the DIRECTORY for the photo you want edited(Excluding photo name):");
		String filepath = input.next();
		System.out.println("Please enter the file name of photo(Without the whole filepath):");
		String photo = input.next();
		System.out.println("Please enter the initial of color filter or photo filter:");
		String s = input.next();
		//Find first character of string
        char c = s.toUpperCase().charAt(0);
        //Use first character to detect whether the user want a photo or color filter
        if (c == 'C'){
        	//Takes the first character of an answer to decide which color to filter
        	System.out.println("Please enter the initial of color filter: Red, Green, or Blue");
    		String s2 = input.next();
            char c2 = s2.toUpperCase().charAt(0);
            if (c2 == 'G'){
                System.out.println("You wanted a green filter");
                colorFilterGreen(filepath, photo);
            }
            else if (c2 == 'R'){
                System.out.println("You wanted a red filter");
                colorFilterRed(filepath, photo);
            }
            else if (c2 == 'B'){
                System.out.println("You wanted a blue filter");
                colorFilterBlue(filepath, photo);
            }
        }
        else if (c == 'P'){
        	//Takes the first character of an answer to decide which filter to apply
            System.out.println("Please enter the initial of photo filter: Inverted, Black and White, Grayscale, Sepia, or Mystery");
    		String s2 = input.next();
            char c2 = s2.toUpperCase().charAt(0);
            if (c2 == 'I'){
                System.out.println("You wanted an inversion");
                photoFilterInverted(filepath, photo);
            }
            else if (c2 == 'B'){
                System.out.println("You wanted a black and white filter");
                photoFilterBlackAndWhite(filepath, photo);
            }
            else if (c2 == 'G'){
                System.out.println("You wanted a grayscale filter");
                photoFilterGrayscale(filepath, photo);
            }
            else if (c2 == 'S'){
                System.out.println("You wanted a sepia filter");
                photoFilterSepia(filepath, photo);
            }
            else if (c2 == 'M'){
                System.out.println("You wanted a mystery filter");
                photoFilterMystery(filepath, photo);
            }
            else {
                System.out.println("Initial not recognized");
            }
        }
        else {
            System.out.println("Initial not recognized");
        }
	}
	//Method that takes the directory and photo name to invert the photo
	public static void photoFilterInverted(String filepath, String photo) {
	try { 
	//Makes a full filepath using the directory and photo name
	String file = filepath.concat(photo);
	File input = new File(file); 
	//Reads the photo
	BufferedImage image = ImageIO.read(input); 
	//Nested loop to go over every pixel and subtract the old values of argb from 255 and set the pixel to the new values
	for (int i = 0; i < image.getWidth(); i++) {
		for (int n = 0; n < image.getHeight(); n++) {
			int x_location = i; 
			int y_location = n; 
			int pixel = image.getRGB(x_location, y_location);
			int alpha = (pixel >> 24) & 0xff; 
			int red = (pixel >> 16) & 0xff; 
			int green = (pixel >> 8) & 0xff; 
			int blue = pixel & 0xff; 
			int new_alpha = 255 - alpha;
			int new_red = 255 - red; 
			int new_green = 255 - green; 
			int new_blue = 255 - blue; 
			int newPixel = (new_alpha << 24) | (new_red << 16) | (new_green << 8) | new_blue; 
			image.setRGB(x_location, y_location, newPixel);
		}
	}
	//Output in the same directory with a tag of inverted
	String outputPath = filepath + "inverted_" + photo; 
	File output = new File(outputPath); 
	ImageIO.write(image, "jpg", output); 
	System.out.println("Output file created at: " + outputPath);
	} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to make the photo black and white
	public static void photoFilterBlackAndWhite(String filepath, String photo) {
		try { 
		//Makes a full filepath using the directory and photo name
		String file = filepath.concat(photo);
		File input = new File(file);
		//Reads the photo
		BufferedImage image = ImageIO.read(input); 
		//Nested loop to go over every pixel and look at the average rgb value
		//If it is over 128, sets the pixel to black. Otherwise, it sets the pixel to white
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff;
				int new_red = 0; 
				int new_green = 0; 
				int new_blue = 0;
				if (((red + green + blue) / 3) >= 128) {
				new_red = 255; 
				new_green = 255; 
				new_blue = 255;
				}
				int newPixel = (alpha << 24) | (new_red << 16) | (new_green << 8) | new_blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of black and white
		String outputPath = filepath + "black_and_white_" + photo;
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to make it grayscale
	public static void photoFilterGrayscale(String filepath, String photo) {
		try { 
		//Makes a full filepath using the directory and photo name
		String file = filepath.concat(photo);
		File input = new File(file); 
		//Reads the photo
		BufferedImage image = ImageIO.read(input);
		//Nested loop to go over every pixel and look at the average rgb value and set each value to the average
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff;
				int average = (((red + green + blue) / 3));
				int new_red = average; 
				int new_green = average; 
				int new_blue = average;
				int newPixel = (alpha << 24) | (new_red << 16) | (new_green << 8) | new_blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of grayscale
		String outputPath = filepath + "grayscale_" + photo;
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to make it sepia
	public static void photoFilterSepia(String filepath, String photo) {
		try { 
		//Makes the photo grayscale
		photoFilterGrayscale(filepath, photo);
		//Makes a full filepath using the directory and the grayscale photo
		String file = filepath.concat("grayscale_");
		file = file.concat(photo);
		File input = new File(file); 
		//Reads the photo
		BufferedImage image = ImageIO.read(input);
		//Nested loop to go over every pixel and modify the red and blue based on the current value of red
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff;
				int new_red = red;
				int new_blue = blue;
				if (red < 63) {
					new_red += (red * 0.15);
					new_blue -= (blue * 0.15);
				}
				else if (red < 192) {
					new_red += (red * 0.1);
					new_blue -= (blue * 0.1);
				}
				int newPixel = (alpha << 24) | (new_red << 16) | (green << 8) | new_blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of sepia
		String outputPath = filepath + "sepia_" + photo; 
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to apply the red filter
	public static void colorFilterRed(String filepath, String photo) {
		try { 
		//Makes a full filepath using the directory and the photo name
		String file = filepath.concat(photo);
		File input = new File(file);
		//Reads the photo
		BufferedImage image = ImageIO.read(input);
		//Nested loop to go over every pixel and modify the red value based on its current value
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff; 
				int new_red = red;
				if (red < 215) {
					new_red += 40;
				}
				else {
					new_red = 255;
				}
				int newPixel = (alpha << 24) | (new_red << 16) | (green << 8) | blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of red
		String outputPath = filepath + "red_" + photo; 
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to apply the blue filter
	public static void colorFilterBlue(String filepath, String photo) {
		try { 
		//Makes a full filepath using the directory and the photo name
		String file = filepath.concat(photo);
		File input = new File(file);
		//Reads the photo
		BufferedImage image = ImageIO.read(input);
		//Nested loop to go over every pixel and modify the blue value based on its current value
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff; 
				int new_blue = blue;
				if (blue < 215) {
					new_blue += 40;
				}
				else {
					new_blue = 255;
				}
				int newPixel = (alpha << 24) | (red << 16) | (green << 8) | new_blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of blue
		String outputPath = filepath + "blue_" + photo;
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to apply the blue filter
	public static void colorFilterGreen(String filepath, String photo) {
		try { 
		//Makes a full filepath using the directory and the photo name
		String file = filepath.concat(photo);
		File input = new File(file);
		//Reads the photo
		BufferedImage image = ImageIO.read(input);
		//Nested loop to go over every pixel and modify the green value based on its current value
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n;
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff; 
				int new_green = green;
				if (green < 215) {
					new_green += 40;
				}
				else {
					new_green = 255;
				}
				int newPixel = (alpha << 24) | (red << 16) | (new_green << 8) | blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of green
		String outputPath = filepath + "green_" + photo; 
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
	}
	//Method that takes the directory and photo name to apply a mystery filter
	public static void photoFilterMystery(String filepath, String photo) {
		try {
		//Makes a full filepath using the directory and the photo name
		String file = filepath.concat(photo);
		File input = new File(file);
		//Reads the photo
		BufferedImage image = ImageIO.read(input); 
		//Creating variables for the center of the x and y axes
		int midy = image.getHeight() / 2;
		int midx = image.getWidth() / 2;
		//Nested loop to go over every pixel and calculate its distance from 
		//the middle and then increase each value by a fifth of that distance
		for (int i = 0; i < image.getWidth(); i++) {
			for (int n = 0; n < image.getHeight(); n++) {
				int x_location = i; 
				int y_location = n; 
				int diff = (Math.abs(x_location - midx) + Math.abs(y_location - midy)) / 5;
				int pixel = image.getRGB(x_location, y_location);
				int alpha = (pixel >> 24) & 0xff; 
				int red = (pixel >> 16) & 0xff; 
				int green = (pixel >> 8) & 0xff; 
				int blue = pixel & 0xff; 
				int new_alpha = diff + alpha;
				int new_red = diff + red; 
				int new_green = diff + green; 
				int new_blue = diff + blue; 
				int newPixel = (new_alpha << 24) | (new_red << 16) | (new_green << 8) | new_blue; 
				image.setRGB(x_location, y_location, newPixel);
			}
		}
		//Output in the same directory with a tag of mystery
		String outputPath = filepath + "mystery_" + photo; 
		File output = new File(outputPath); 
		ImageIO.write(image, "jpg", output); 
		System.out.println("Output file created at: " + outputPath);
		} catch (IOException e) {e.printStackTrace();} 
		}
} 