/*
Name: KArtikay Kaushik
Project Function: Main cpp file that will be expanded upon and loaded into a web domain later.
*/
#include <iostream>
#include <fstream>
#include <vector>
#include <string>
#include <sstream>

using namespace std;

vector<string> notes;

/*
Function to load and display the notes stored in the files.
*/
void loadNotes()
{
    ifstream file("notes.txt");

    if (!file)
    {
        cout << "Could not open notes.txt\n";
        return;
    }

    string line;

    while (getline(file, line))
    {
        notes.push_back(line);
    }

    file.close();

    cout << "\nNotes loaded successfully.\n";
}

void displayNotes()
{
    cout << "\n===== STUDY NOTES =====\n";

    for (string note : notes)
    {
        cout << note << endl;
    }
}

/*
Topic Search Function.
*/
void searchTopic()
{
    string keyword;

    cout << "\nEnter keyword: ";
    cin.ignore();
    getline(cin, keyword);

    cout << "\nResults:\n";

    bool found = false;

    for (string note : notes)
    {
        if (note.find(keyword) != string::npos)
        {
            cout << note << endl;
            found = true;
        }
    }

    if (!found)
    {
        cout << "No matching notes found.\n";
    }
}

/*
Letting it generate a summary of the notes in the .txt
*/
void generateSummary()
{
    cout << "\n===== AI SUMMARY =====\n";

    int limit = min((int)notes.size(), 5);

    for (int i = 0; i < limit; i++)
    {
        cout << "- " << notes[i] << endl;
    }
}

/*
Flashcard creation
*/
void createFlashcards()
{
    ofstream output("flashcards.txt");

    for (string note : notes)
    {
        output << "Question: Explain -> "
               << note << endl;

        output << "Answer: "
               << note << "\n\n";
    }

    output.close();

    cout << "\nFlashcards generated successfully.\n";
}

/*
Quiz Generation function.
*/
void generateQuiz()
{
    cout << "\n===== PRACTICE QUIZ =====\n";

    int count = 1;

    for (string note : notes)
    {
        cout << count
             << ". What do you know about:\n";

        cout << note << "?\n\n";

        count++;

        if (count > 5)
            break;
    }
}

int main()
{
    int choice;

    loadNotes();

    do
    {
        cout << "\n";
        cout << "==============================\n";
        cout << " AI STUDY ASSISTANT\n";
        cout << "==============================\n";
        cout << "1. View Notes\n";
        cout << "2. Search Notes\n";
        cout << "3. Generate Summary\n";
        cout << "4. Create Flashcards\n";
        cout << "5. Generate Quiz\n";
        cout << "6. Exit\n";
        cout << "Choice: ";

        cin >> choice;

        switch (choice)
        {
            case 1:
                displayNotes();
                break;

            case 2:
                searchTopic();
                break;

            case 3:
                generateSummary();
                break;

            case 4:
                createFlashcards();
                break;

            case 5:
                generateQuiz();
                break;

            case 6:
                cout << "\nGoodbye!\n";
                break;

            default:
                cout << "\nInvalid choice.\n";
        }

    } while (choice != 6);

    return 0;
}
