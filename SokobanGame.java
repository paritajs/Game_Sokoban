//Name: Paritaj
//Date: December 18, 2025
//Purpose: Final project game (Sokoban)

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.applet.Applet;

public class SokobanGame extends Applet implements ActionListener
{

    int score = 0;
    JLabel scoreLabel;

    Panel p_card;  //to hold all of the screens
    Panel card1, card2, card3, card4, card5;
    CardLayout cdLayout = new CardLayout ();

    //grid
    int row = 7;
    int col = 7;

    int level = 1;

    JLabel a[] = new JLabel [row * col];
    //on screen
    int x = 3;
    int y = 2;


    //level 1
    char ground[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'g', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'b', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};


    int level2 = 2;

    int x1 = 3;
    int y1 = 2;

    //level 2
    char ground1[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'g', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top1[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'b', 'n', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'b', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    int level3 = 3;

    //level 3
    int x2 = 3;
    int y2 = 2;

    char ground2[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'g', 'w'},
	    {'w', 'g', 'n', 'g', 'n', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'n', 'g', 'n', 'n', 'n', 'w'},
	    {'w', 'g', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};

    char top2[] [] = {{'w', 'w', 'w', 'w', 'w', 'w', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'b', 'n', 'n', 'n', 'n', 'w'},
	    {'w', 'b', 'n', 'n', 'b', 'n', 'w'},
	    {'w', 'n', 'b', 'n', 'n', 'n', 'w'},
	    {'w', 'w', 'w', 'w', 'w', 'w', 'w'}};


    public void init ()
    {
	p_card = new Panel ();
	p_card.setLayout (cdLayout);
	screen1 ();
	screen2 ();
	screen3 ();
	screen4 ();
	//instructions screen
	screenInstructions ();
	screen5 ();
	resize (500, 550);
	setLayout (new BorderLayout ());
	add ("Center", p_card);
    }


    public void screen1 ()
    { //splash screen is set up.
	card1 = new Panel ();
	card1.setBackground (new Color (150, 190, 250));
	JButton screen1 = new JButton (createImageIcon ("open.png"));
	screen1.setActionCommand ("s2");
	screen1.addActionListener (this);
	screen1.setBorder (null);
	card1.add (screen1);
	p_card.add ("1", card1);
    }


    public void screen2 ()
    { //screen 2 is set up.
	card2 = new Panel ();
	card2.setBackground (new Color (150, 190, 250));
	JButton screen1 = new JButton (createImageIcon ("instructions.png"));
	screen1.setActionCommand ("s3");
	screen1.addActionListener (this);
	screen1.setBorder (null);
	card2.add (screen1);
	p_card.add ("2", card2);
    }


    public void screen3 ()
    { //screen 3 is set up.
	card3 = new Panel ();
	card3.setBackground (new Color (150, 190, 250));
	JLabel title = new JLabel ("Sokoban Game");
	JButton next = new JButton ("Next");
	next.setBackground (new Color (50, 90, 250));
	next.setForeground (new Color (250, 250, 250));
	JButton right = new JButton ("Right");
	right.setBackground (new Color (50, 90, 250));
	right.setForeground (new Color (250, 250, 250));
	JButton left = new JButton ("Left");
	left.setBackground (new Color (50, 90, 250));
	left.setForeground (new Color (250, 250, 250));
	JButton up = new JButton ("Up");
	up.setBackground (new Color (50, 90, 250));
	up.setForeground (new Color (250, 250, 250));
	JButton down = new JButton ("Down");
	down.setBackground (new Color (50, 90, 250));
	down.setForeground (new Color (250, 250, 250));
	JButton instructions = new JButton ("Instructions");
	instructions.setBackground (new Color (50, 90, 250));
	instructions.setForeground (new Color (250, 250, 250));
	JButton reset = new JButton ("Reset");
	reset.setBackground (new Color (50, 90, 250));
	reset.setForeground (new Color (250, 250, 250));
	next.setActionCommand ("s4");
	next.addActionListener (this);



	//Set up grid
	Panel p = new Panel (new GridLayout (row, col));
	int move = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [move] = new JLabel (createImageIcon (ground [i] [j] + "" + top [i] [j] + ".png"));
		//change to be your size
		a [move].setPreferredSize (new Dimension (64, 64));
		p.add (a [move]);
		move++;
	    }
	}

	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));

	JButton Up = new JButton ("Up");
	up.setActionCommand ("up");
	up.addActionListener (this);
	JButton Down = new JButton ("Down");
	down.setActionCommand ("down");
	down.addActionListener (this);
	JButton Right = new JButton ("Right");
	right.setActionCommand ("right");
	right.addActionListener (this);
	JButton Left = new JButton ("Left");
	left.setActionCommand ("left");
	left.addActionListener (this);
	JButton Instructions = new JButton ("Instructions");
	instructions.setActionCommand ("Instructions");
	instructions.addActionListener (this);
	JButton Reset = new JButton ("Reset");
	reset.setActionCommand ("Reset");
	reset.addActionListener (this);
	JButton Next = new JButton ("Next");
	next.setActionCommand ("Next");
	next.addActionListener (this);


	card3.add (title);
	card3.add (next);
	card3.add (reset);
	card3.add (instructions);

	card3.add (p);

	Panel dir = new Panel (new GridLayout (2, 3));
	JLabel filler = new JLabel ("");
	JLabel filler2 = new JLabel ("");
	dir.add (filler);
	dir.add (up);
	dir.add (filler2);

	dir.add (left);
	dir.add (down);
	dir.add (right);
	card3.add (dir);

	scoreLabel = new JLabel ("Score: 0");
	card3.add (scoreLabel);

	p_card.add ("3", card3);
    }


    public void screen4 ()
    { //screen 4 is set up.
	//winning screen
	card4 = new Panel ();
	card4.setBackground (new Color (150, 190, 250));
	JButton screen1 = new JButton (createImageIcon ("winning.png"));
	screen1.setActionCommand ("s4");
	screen1.addActionListener (this);
	screen1.setBorder (null);
	card4.add (screen1);
	p_card.add ("4", card4);


    }


    //for the instructions button
    public void screenInstructions ()
    {
	Panel cardInstructions = new Panel ();
	cardInstructions.setBackground (new Color (150, 190, 250));
	JButton image = new JButton (createImageIcon ("instructions.png"));
	image.setBorder (null);
	cardInstructions.add (image);
	p_card.add ("instructions", cardInstructions);
    }



    public void screen5 ()
    { //screen 5 is set up.
	card5 = new Panel ();
	card5.setBackground (Color.cyan);
	JLabel title = new JLabel ("You Lost. It's okay!");
	JButton next = new JButton ("Back to Introduction?");
	next.setActionCommand ("s1");
	next.addActionListener (this);
	JButton end = new JButton ("Quit?");
	end.setActionCommand ("s6");
	end.addActionListener (this);
	card5.add (title);
	card5.add (next);
	card5.add (end);
	p_card.add ("5", card5);
    }


    protected static ImageIcon createImageIcon (String path)
    { //change the red to your class name
	java.net.URL imgURL = SokobanGame.class.getResource (path);
	if (imgURL != null)
	{
	    return new ImageIcon (imgURL);
	}
	else
	{
	    System.err.println ("Couldn't find file: " + path);
	    return null;
	}
    }


    public void redraw ()
    {
	int move = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [move].setIcon (createImageIcon (ground [i] [j] + "" + top [i] [j] + ".png"));
		move++;
	    }
	}
	countPoints ();

    }


    public void moveUp ()
    {
	//wall
	if (top [x - 1] [y] == 'w')
	    showStatus ("Wall. Can't go there");
	//either goal or nothing
	else if (top [x - 1] [y] == 'n')
	{
	    x--;
	    showStatus ("Moving up");
	}


	//box
	else if (top [x - 1] [y] == 'b')
	{
	    if (x - 2 >= 0 && top [x - 2] [y] == 'n')
	    {
		top [x - 2] [y] = 'b';
		top [x - 1] [y] = 'n';
		x--;
		showStatus ("Pushing the box!");
	    }
	    else
		showStatus ("Santa! can't move there");
	}


	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "up.png"));
    }


    public void moveDown ()
    {
	//wall
	if (top [x + 1] [y] == 'w')
	    showStatus ("Wall. Can't go there");
	//either goal or nothing
	else if (top [x + 1] [y] == 'n')
	{
	    x++;
	    showStatus ("Moving down");
	}


	//box
	else if (top [x + 1] [y] == 'b')
	{
	    if (x + 2 < row && top [x + 2] [y] == 'n')
	    {
		top [x + 2] [y] = 'b';
		top [x + 1] [y] = 'n';
		x++;
		showStatus ("Pushing the box!");
	    }
	    else
		showStatus ("Santa! can't move there");
	}


	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));
    }


    public void moveLeft ()
    {
	//wall
	if (top [x] [y - 1] == 'w')
	    showStatus ("Wall. Can't go there");

	else if (top [x] [y - 1] == 'n')
	{
	    y--;
	    showStatus ("Moving left");
	}


	else if (top [x] [y - 1] == 'b')
	{
	    if (y - 2 >= 0 && top [x] [y - 2] == 'n')
	    {
		top [x] [y - 2] = 'b';
		top [x] [y - 1] = 'n';
		y--;
		showStatus ("Pushing the box!");
	    }
	    else
		showStatus ("Santa! can't move there");
	}


	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "left.png"));
    }


    public void moveRight ()
    {


	//wall
	if (top [x] [y + 1] == 'w')
	    showStatus ("Wall. Can't go there");

	else if (top [x] [y + 1] == 'n')
	{
	    y++;
	    showStatus ("Moving right");
	}


	else if (top [x] [y + 1] == 'b')
	{
	    if (y + 2 < col && top [x] [y + 2] == 'n')
	    {
		top [x] [y + 2] = 'b';
		top [x] [y + 1] = 'n';
		y++;
		showStatus ("Pushing the box!");
	    }
	    else
		showStatus ("Santa! can't move there");

	}


	//update screen
	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));
    }


    public void countPoints ()
    {
	int points = 0;

	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		if (top [i] [j] == 'b' && ground [i] [j] == 'g')
		{
		    points += 2; // 2 points per box on goal
		}
	    }
	}

	score = points;
	scoreLabel.setText ("Score: " + score);
    }


    public void next ()
    {
	level++; // next level

	if (level == 2)
	{
	    copyOver (ground, ground1);
	    copyOver (top, top1);
	    x = x1;
	    y = y1;
	}


	else if (level == 3)
	{
	    copyOver (ground, ground2);
	    copyOver (top, top2);
	    x = x2;
	    y = y2;
	}


	else
	{
	    // If theres no more levels left, then show winning screen
	    cdLayout.show (p_card, "4");
	    return;
	}


	redraw ();
	a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));

	// for the next level

	score = 0;
	scoreLabel.setText ("Score: " + score);
    }


    //reset button
    public void Reset ()
    {

	if (level == 1)

	    {
		copyOver (ground, ground1);
		copyOver (top, top1);
		x = x1;
		y = y1;
	    }


	else if (level == 2)

	    {
		copyOver (ground, ground2);
		copyOver (top, top2);
		x = x2;
		y = y2;

	    }


	{

	    if (level == 3)

		copyOver (ground, ground2);
	    copyOver (top, top2);
	    x = x2;
	    y = y2;


	    redraw ();
	    a [x * col + y].setIcon (createImageIcon (ground [x] [y] + "down.png"));


	    score = 0;
	    scoreLabel.setText ("Score: " + score);
	}
    }



    public void copyOver (char a[] [], char b[] [])
    {
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		a [i] [j] = b [i] [j];
	    }
	}
    }



    public void actionPerformed (ActionEvent e)
    { //moves between the screens
	if (e.getActionCommand ().equals ("s1"))
	    cdLayout.show (p_card, "1");
	else if (e.getActionCommand ().equals ("s2"))
	    cdLayout.show (p_card, "2");
	else if (e.getActionCommand ().equals ("s3"))
	    cdLayout.show (p_card, "3");
	else if (e.getActionCommand ().equals ("s4"))
	    cdLayout.show (p_card, "4");
	else if (e.getActionCommand ().equals ("s5"))
	    cdLayout.show (p_card, "5");
	else if (e.getActionCommand ().equals ("s6"))
	    System.exit (0);
	else if (e.getActionCommand ().equals ("up"))
	    moveUp ();
	else if (e.getActionCommand ().equals ("down"))
	    moveDown ();
	else if (e.getActionCommand ().equals ("left"))
	    moveLeft ();
	else if (e.getActionCommand ().equals ("right"))
	    moveRight ();
	else if (e.getActionCommand ().equals ("Reset"))
	    Reset ();
	else if (e.getActionCommand ().equals ("Next"))
	    next ();
	else if (e.getActionCommand ().equals ("screen1"))
	    cdLayout.show (p_card, "s2");
	else if (e.getActionCommand ().equals ("screen2"))
	    cdLayout.show (p_card, "s3");
	else if (e.getActionCommand ().equals ("Instructions"))
	{
	    cdLayout.show (p_card, "instructions");
	}
    }
}


