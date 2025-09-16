package com.example.data

import com.example.database.DatabaseConfig
import com.example.models.*
import java.time.LocalDate

object TestDataGenerator {
    
    private val movies = listOf(
        Movie(0, "The Shawshank Redemption", "Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.", 9.3, 1994, "https://example.com/shawshank.jpg", ""),
        Movie(0, "The Godfather", "The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.", 9.2, 1972, "https://example.com/godfather.jpg", ""),
        Movie(0, "The Dark Knight", "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests of his ability to fight injustice.", 9.0, 2008, "https://example.com/darkknight.jpg", ""),
        Movie(0, "Pulp Fiction", "The lives of two mob hitmen, a boxer, a gangster and his wife, and a pair of diner bandits intertwine in four tales of violence and redemption.", 8.9, 1994, "https://example.com/pulpfiction.jpg", ""),
        Movie(0, "Forrest Gump", "The presidencies of Kennedy and Johnson, the Vietnam War, the Watergate scandal and other historical events unfold from the perspective of an Alabama man with an IQ of 75.", 8.8, 1994, "https://example.com/forrestgump.jpg", ""),
        Movie(0, "Inception", "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O.", 8.8, 2010, "https://example.com/inception.jpg", ""),
        Movie(0, "The Matrix", "A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers.", 8.7, 1999, "https://example.com/matrix.jpg", ""),
        Movie(0, "Goodfellas", "The story of Henry Hill and his life in the mob, covering his relationship with his wife Karen Hill and his mob partners Jimmy Conway and Tommy DeVito.", 8.7, 1990, "https://example.com/goodfellas.jpg", ""),
        Movie(0, "The Lord of the Rings: The Fellowship of the Ring", "A meek Hobbit from the Shire and eight companions set out on a journey to destroy the powerful One Ring and save Middle-earth from the Dark Lord Sauron.", 8.8, 2001, "https://example.com/lotr1.jpg", ""),
        Movie(0, "Fight Club", "An insomniac office worker and a devil-may-care soap maker form an underground fight club that evolves into much more.", 8.8, 1999, "https://example.com/fightclub.jpg", ""),
        Movie(0, "The Lord of the Rings: The Return of the King", "Gandalf and Aragorn lead the World of Men against Sauron's army to draw his gaze from Frodo and Sam as they approach Mount Doom with the One Ring.", 8.9, 2003, "https://example.com/lotr3.jpg", ""),
        Movie(0, "Star Wars: Episode IV - A New Hope", "Luke Skywalker joins forces with a Jedi Knight, a cocky pilot, a Wookiee and two droids to save the galaxy from the Empire's world-destroying battle station.", 8.6, 1977, "https://example.com/starwars4.jpg", ""),
        Movie(0, "The Lord of the Rings: The Two Towers", "While Frodo and Sam edge closer to Mordor with the help of the shifty Gollum, the divided fellowship makes a stand against Sauron's new ally, Saruman, and his hordes of Isengard.", 8.7, 2002, "https://example.com/lotr2.jpg", ""),
        Movie(0, "One Flew Over the Cuckoo's Nest", "A criminal pleads insanity and is admitted to a mental institution, where he rebels against the oppressive nurse and rallies up the scared patients.", 8.7, 1975, "https://example.com/cuckoosnest.jpg", ""),
        Movie(0, "Good Will Hunting", "Will Hunting, a janitor at M.I.T., has a gift for mathematics, but needs help from a psychologist to find direction in his life.", 8.3, 1997, "https://example.com/goodwillhunting.jpg", ""),
        Movie(0, "The Silence of the Lambs", "A young F.B.I. cadet must receive the help of an incarcerated and manipulative cannibal killer to help catch another serial killer.", 8.6, 1991, "https://example.com/silenceofthelambs.jpg", ""),
        Movie(0, "It's a Wonderful Life", "An angel is sent from Heaven to help a desperately frustrated businessman by showing him what life would have been like if he had never existed.", 8.6, 1946, "https://example.com/wonderfullife.jpg", ""),
        Movie(0, "City of God", "In the slums of Rio, two kids' paths diverge as one struggles to become a photographer and the other a kingpin.", 8.6, 2002, "https://example.com/cityofgod.jpg", ""),
        Movie(0, "Saving Private Ryan", "Following the Normandy Landings, a group of U.S. soldiers go behind enemy lines to retrieve a paratrooper whose brothers have been killed in action.", 8.6, 1998, "https://example.com/savingprivateryan.jpg", ""),
        Movie(0, "The Green Mile", "The lives of guards on Death Row are affected by one of their charges: a black man accused of child murder and rape, yet who has a mysterious gift.", 8.6, 1999, "https://example.com/greenmile.jpg", ""),
        Movie(0, "Interstellar", "A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.", 8.6, 2014, "https://example.com/interstellar.jpg", ""),
        Movie(0, "Life Is Beautiful", "When an open-minded Jewish librarian and his son become victims of the Holocaust, he uses a perfect mixture of will, humor, and imagination to protect his son from the dangers around their camp.", 8.6, 1997, "https://example.com/lifeisbeautiful.jpg", ""),
        Movie(0, "The Usual Suspects", "A sole survivor tells of the twisty events leading up to a horrific gun battle on a boat, which began when five criminals met at a seemingly random police lineup.", 8.5, 1995, "https://example.com/usualssuspects.jpg", ""),
        Movie(0, "Léon: The Professional", "Mathilda, a 12-year-old girl, is reluctantly taken in by Léon, a professional assassin, after her family is murdered.", 8.5, 1994, "https://example.com/leon.jpg", ""),
        Movie(0, "Spirited Away", "During her family's move to the suburbs, a sullen 10-year-old girl wanders into a world ruled by witches and populated by strange creatures.", 8.6, 2001, "https://example.com/spiritedaway.jpg", ""),
        Movie(0, "The Lion King", "Lion prince Simba and his father are targeted by his bitter uncle, who wants to ascend the throne himself.", 8.5, 1994, "https://example.com/lionking.jpg", ""),
        Movie(0, "American History X", "A former neo-nazi skinhead tries to prevent his younger brother from going down the same wrong path that he did.", 8.5, 1998, "https://example.com/americanhistoryx.jpg", ""),
        Movie(0, "The Departed", "An undercover cop and a mole in the police attempt to identify each other while infiltrating an Irish gang in South Boston.", 8.5, 2006, "https://example.com/departed.jpg", ""),
        Movie(0, "Whiplash", "A promising young drummer enrolls at a cut-throat music conservatory where he dreams of greatness.", 8.5, 2014, "https://example.com/whiplash.jpg", ""),
        Movie(0, "The Prestige", "After a tragic accident, two stage magicians engage in a battle to create the ultimate illusion while sacrificing everything they have to outwit each other.", 8.5, 2006, "https://example.com/prestige.jpg", "")
    )
    
    private val books = listOf(
        Book(0, "1984", "George Orwell", "A dystopian social science fiction novel about totalitarian control and surveillance.", ""),
        Book(0, "To Kill a Mockingbird", "Harper Lee", "The story of young Scout Finch and her father Atticus, a lawyer who defends a black man falsely accused of rape.", ""),
        Book(0, "The Great Gatsby", "F. Scott Fitzgerald", "A story of the fabulously wealthy Jay Gatsby and his love for the beautiful Daisy Buchanan.", ""),
        Book(0, "Pride and Prejudice", "Jane Austen", "The story of Elizabeth Bennet and her relationship with the proud Mr. Darcy.", ""),
        Book(0, "The Catcher in the Rye", "J.D. Salinger", "The story of Holden Caulfield, a teenager who has been expelled from prep school.", ""),
        Book(0, "Lord of the Flies", "William Golding", "A group of British boys stranded on an uninhabited island and their disastrous attempt to govern themselves.", ""),
        Book(0, "The Hobbit", "J.R.R. Tolkien", "The story of Bilbo Baggins, a hobbit who goes on an unexpected journey.", ""),
        Book(0, "Harry Potter and the Philosopher's Stone", "J.K. Rowling", "The first book in the Harry Potter series about a young wizard.", ""),
        Book(0, "The Chronicles of Narnia", "C.S. Lewis", "A series of fantasy novels about children who discover the magical world of Narnia.", ""),
        Book(0, "The Alchemist", "Paulo Coelho", "A story about a young Andalusian shepherd who travels from his homeland in Spain to the Egyptian desert.", ""),
        Book(0, "The Little Prince", "Antoine de Saint-Exupéry", "A story about a young prince who visits various planets in space.", ""),
        Book(0, "The Kite Runner", "Khaled Hosseini", "The story of Amir, a young boy from Kabul, and his journey of redemption.", ""),
        Book(0, "Life of Pi", "Yann Martel", "The story of Pi Patel, a young man who survives a shipwreck and is stranded on a lifeboat with a Bengal tiger.", ""),
        Book(0, "The Book Thief", "Markus Zusak", "The story of Liesel Meminger, a young girl living in Nazi Germany during World War II.", ""),
        Book(0, "The Fault in Our Stars", "John Green", "The story of Hazel Grace Lancaster, a 16-year-old cancer patient, and her relationship with Augustus Waters.", ""),
        Book(0, "The Hunger Games", "Suzanne Collins", "The story of Katniss Everdeen, a teenager who volunteers to take her sister's place in a televised fight to the death.", ""),
        Book(0, "The Da Vinci Code", "Dan Brown", "A mystery thriller about a symbologist who becomes involved in a conspiracy involving the Catholic Church.", ""),
        Book(0, "The Girl with the Dragon Tattoo", "Stieg Larsson", "A mystery thriller about a journalist and a computer hacker who investigate a decades-old disappearance.", ""),
        Book(0, "The Help", "Kathryn Stockett", "The story of African American maids working in white households in Jackson, Mississippi, during the early 1960s.", ""),
        Book(0, "The Time Traveler's Wife", "Audrey Niffenegger", "The story of Henry DeTamble, a librarian with a genetic disorder that causes him to time travel unpredictably.", ""),
        Book(0, "The Road", "Cormac McCarthy", "A post-apocalyptic novel about a father and son traveling through a devastated landscape.", ""),
        Book(0, "The Lovely Bones", "Alice Sebold", "The story of Susie Salmon, a 14-year-old girl who is murdered and watches over her family from heaven.", ""),
        Book(0, "The Curious Incident of the Dog in the Night-Time", "Mark Haddon", "The story of Christopher Boone, a 15-year-old boy with autism who investigates the death of a neighbor's dog.", ""),
        Book(0, "The Secret Life of Bees", "Sue Monk Kidd", "The story of Lily Owens, a 14-year-old girl who runs away from home with her black housekeeper.", ""),
        Book(0, "The Poisonwood Bible", "Barbara Kingsolver", "The story of an American family who moves to the Belgian Congo in 1959.", ""),
        Book(0, "The Namesake", "Jhumpa Lahiri", "The story of Gogol Ganguli, a first-generation American born to Indian immigrants.", ""),
        Book(0, "The Brief Wondrous Life of Oscar Wao", "Junot Díaz", "The story of Oscar de León, a Dominican-American who dreams of becoming a science fiction writer.", ""),
        Book(0, "The Goldfinch", "Donna Tartt", "The story of Theo Decker, a 13-year-old boy who survives a terrorist attack at the Metropolitan Museum of Art.", ""),
        Book(0, "The Underground Railroad", "Colson Whitehead", "The story of Cora, a slave who escapes from a Georgia plantation and travels north via the Underground Railroad.", ""),
        Book(0, "The Handmaid's Tale", "Margaret Atwood", "A dystopian novel about a totalitarian society where women are subjugated and used for reproduction.", "")
    )
    
    private val quotes = listOf(
        Quote(0, "The only way to do great work is to love what you do.", "Steve Jobs", ""),
        Quote(0, "Innovation distinguishes between a leader and a follower.", "Steve Jobs", ""),
        Quote(0, "Life is what happens to you while you're busy making other plans.", "John Lennon", ""),
        Quote(0, "The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt", ""),
        Quote(0, "It is during our darkest moments that we must focus to see the light.", "Aristotle", ""),
        Quote(0, "The way to get started is to quit talking and begin doing.", "Walt Disney", ""),
        Quote(0, "Don't be pushed around by the fears in your mind. Be led by the dreams in your heart.", "Roy T. Bennett", ""),
        Quote(0, "Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill", ""),
        Quote(0, "The only impossible journey is the one you never begin.", "Tony Robbins", ""),
        Quote(0, "In the middle of difficulty lies opportunity.", "Albert Einstein", ""),
        Quote(0, "Believe you can and you're halfway there.", "Theodore Roosevelt", ""),
        Quote(0, "The only person you are destined to become is the person you decide to be.", "Ralph Waldo Emerson", ""),
        Quote(0, "Go confidently in the direction of your dreams. Live the life you have imagined.", "Henry David Thoreau", ""),
        Quote(0, "When you have a dream, you've got to grab it and never let go.", "Carol Burnett", ""),
        Quote(0, "Nothing is impossible, the word itself says 'I'm possible'!", "Audrey Hepburn", ""),
        Quote(0, "There is nothing impossible to they who will try.", "Alexander the Great", ""),
        Quote(0, "The bad news is time flies. The good news is you're the pilot.", "Michael Altshuler", ""),
        Quote(0, "Life has got all those twists and turns. You've got to hold on tight and off you go.", "Nicole Kidman", ""),
        Quote(0, "Keep your face always toward the sunshine—and shadows will fall behind you.", "Walt Whitman", ""),
        Quote(0, "Be courageous. Challenge orthodoxy. Stand up for what you believe in.", "Elon Musk", ""),
        Quote(0, "You make a choice: continue living your life feeling muddled in this abyss of self-misunderstanding, or you find your identity independent of it.", "Charlize Theron", ""),
        Quote(0, "You define your own life. Don't let other people write your script.", "Oprah Winfrey", ""),
        Quote(0, "You are never too old to set another goal or to dream a new dream.", "C.S. Lewis", ""),
        Quote(0, "At the end of the day, whether or not those people are comfortable with how you're living your life doesn't matter. What matters is whether you're comfortable with it.", "Dr. Phil", ""),
        Quote(0, "People tell you the world looks a certain way. Parents tell you how to think. Schools tell you how to think. TV. Religion. And then at a certain point, if you're lucky, you realize you can make up your own mind.", "Tim Minchin", ""),
        Quote(0, "For me, becoming isn't about arriving somewhere or achieving a certain aim. I see it instead as forward motion, a means of evolving, a way to reach continuously toward a better self.", "Michelle Obama", ""),
        Quote(0, "Spread love everywhere you go. Let no one ever come to you without leaving happier.", "Mother Teresa", ""),
        Quote(0, "Do not allow people to dim your shine because they are blinded. Tell them to put some sunglasses on.", "Lady Gaga", ""),
        Quote(0, "If you make your internal life a priority, then everything else you need on the outside will be given to you and it will be extremely clear what the next step is.", "Gabrielle Bernstein", ""),
        Quote(0, "What lies behind you and what lies in front of you, pales in comparison to what lies inside of you.", "Ralph Waldo Emerson", "")
    )
    
    private val words = listOf(
        Word(0, "Serendipity", "Случайное счастливое открытие", "/ˌserənˈdipədē/", ""),
        Word(0, "Ephemeral", "Кратковременный, мимолетный", "/əˈfem(ə)rəl/", ""),
        Word(0, "Ubiquitous", "Вездесущий, повсеместный", "/yo͞oˈbikwədəs/", ""),
        Word(0, "Mellifluous", "Мелодичный, сладкозвучный", "/məˈliflo͞oəs/", ""),
        Word(0, "Petrichor", "Запах земли после дождя", "/ˈpetrəˌkôr/", ""),
        Word(0, "Wanderlust", "Страсть к путешествиям", "/ˈwändərˌləst/", ""),
        Word(0, "Ethereal", "Небесный, эфирный", "/əˈTHirēəl/", ""),
        Word(0, "Ineffable", "Невыразимый словами", "/inˈefəbəl/", ""),
        Word(0, "Luminous", "Светящийся, яркий", "/ˈlo͞omənəs/", ""),
        Word(0, "Resilient", "Устойчивый, упругий", "/rəˈzilyənt/", ""),
        Word(0, "Eloquent", "Красноречивый", "/ˈeləkwənt/", ""),
        Word(0, "Vivacious", "Жизнерадостный, живой", "/vəˈvāSHəs/", ""),
        Word(0, "Whimsical", "Причудливый, капризный", "/ˈ(h)wimzəkəl/", ""),
        Word(0, "Enigmatic", "Загадочный", "/ˌenəɡˈmadik/", ""),
        Word(0, "Benevolent", "Доброжелательный", "/bəˈnevələnt/", ""),
        Word(0, "Magnificent", "Великолепный", "/maɡˈnifəsənt/", ""),
        Word(0, "Pristine", "Нетронутый, чистый", "/ˈprisˌtēn/", ""),
        Word(0, "Radiant", "Сияющий, лучистый", "/ˈrādēənt/", ""),
        Word(0, "Tranquil", "Спокойный, безмятежный", "/ˈtraNGkwəl/", ""),
        Word(0, "Vibrant", "Яркий, живой", "/ˈvībrənt/", ""),
        Word(0, "Captivating", "Очаровательный", "/ˈkaptəˌvādiNG/", ""),
        Word(0, "Exquisite", "Изысканный", "/ikˈskwizət/", ""),
        Word(0, "Harmonious", "Гармоничный", "/härˈmōnēəs/", ""),
        Word(0, "Majestic", "Величественный", "/məˈjestik/", ""),
        Word(0, "Serene", "Спокойный, безмятежный", "/səˈrēn/", ""),
        Word(0, "Sublime", "Возвышенный", "/səˈblīm/", ""),
        Word(0, "Timeless", "Вневременной", "/ˈtīmləs/", ""),
        Word(0, "Unwavering", "Непоколебимый", "/ˌənˈwāvəriNG/", ""),
        Word(0, "Versatile", "Универсальный", "/ˈvərsədl/", ""),
        Word(0, "Zealous", "Ревностный, усердный", "/ˈzeləs/", "")
    )
    
    fun generateTestData() {
        val startDate = LocalDate.now()
        
        for (i in 0 until 30) {
            val currentDate = startDate.plusDays(i.toLong())
            val dateString = currentDate.toString()
            
            // Add movie
            val movie = movies[i % movies.size].copy(date = dateString)
            DatabaseConfig.addMovie(movie)
            
            // Add book
            val book = books[i % books.size].copy(date = dateString)
            DatabaseConfig.addBook(book)
            
            // Add quote
            val quote = quotes[i % quotes.size].copy(date = dateString)
            DatabaseConfig.addQuote(quote)
            
            // Add word
            val word = words[i % words.size].copy(date = dateString)
            DatabaseConfig.addWord(word)
        }
    }
}
