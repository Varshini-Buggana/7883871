console.log('Welcome to the Community Portal');

window.addEventListener('load', () => {
    alert('Community Portal loaded successfully!');
});

document.addEventListener('DOMContentLoaded', () => {
    initPortal();
});

class EventItem {
    constructor({ id, name, date, seats, category, location, price, description, image }) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.seats = seats;
        this.category = category;
        this.location = location;
        this.price = price;
        this.description = description;
        this.image = image;
    }
}

EventItem.prototype.checkAvailability = function () {
    const eventDate = new Date(this.date);
    const today = new Date();
    today.setHours(0, 0, 0, 0);
    return eventDate >= today && this.seats > 0;
};

const eventList = [];
const registrationTrackers = {};
const defaultEvents = [
    {
        id: 'e1',
        name: 'Green Festival',
        date: '2026-08-12',
        seats: 25,
        category: 'festival',
        location: 'Riverfront Park',
        price: 10,
        description: 'A family-friendly festival with eco-friendly activities and local food.',
        image: 'https://via.placeholder.com/320x180?text=Green+Festival'
    },
    {
        id: 'e2',
        name: 'Music Night',
        date: '2026-07-28',
        seats: 12,
        category: 'music',
        location: 'Downtown Square',
        price: 8,
        description: 'Live performances from local bands and community artists.',
        image: 'https://via.placeholder.com/320x180?text=Music+Night'
    },
    {
        id: 'e3',
        name: 'Art Market',
        date: '2026-09-05',
        seats: 30,
        category: 'art',
        location: 'Westside Gallery',
        price: 5,
        description: 'Explore handmade art, crafts, and workshops from local creators.',
        image: 'https://via.placeholder.com/320x180?text=Art+Market'
    },
    {
        id: 'e4',
        name: 'Volunteer Drive',
        date: '2026-07-15',
        seats: 0,
        category: 'volunteer',
        location: 'Community Center',
        price: 0,
        description: 'Support your neighborhood by joining the volunteer registration drive.',
        image: 'https://via.placeholder.com/320x180?text=Volunteer+Drive'
    }
];

const elements = {
    eventCards: document.querySelector('#eventCards'),
    categoryFilter: document.querySelector('#categoryFilter'),
    searchInput: document.querySelector('#searchInput'),
    registrationForm: document.querySelector('#registrationForm'),
    confirmationOutput: document.querySelector('#confirmationOutput'),
    feeInfo: document.querySelector('#feeInfo'),
    feedbackCount: document.querySelector('#feedbackCount'),
    preferenceStatus: document.querySelector('#preferenceStatus'),
    eventStatus: document.querySelector('#eventStatus'),
    findNearbyBtn: document.querySelector('#findNearbyBtn'),
    promoVideo: document.querySelector('#promoVideo'),
    eventType: document.querySelector('#eventType'),
    clearPrefsBtn: document.querySelector('#clearPrefsBtn'),
    phoneInput: document.querySelector('#phone'),
    messageInput: document.querySelector('#message')
};

function createCategoryRegistrationTracker(category) {
    let totalRegistrations = 0;
    return function () {
        totalRegistrations += 1;
        return totalRegistrations;
    };
}

function getRegistrationTracker(category) {
    if (!registrationTrackers[category]) {
        registrationTrackers[category] = createCategoryRegistrationTracker(category);
    }
    return registrationTrackers[category];
}

function addEvent(eventData) {
    const eventObj = new EventItem(eventData);
    eventList.push(eventObj);
}

function filterEventsByCategory(category, callback = event => event.category === category) {
    const filtered = category ? eventList.filter(callback) : [...eventList];
    return filtered;
}

function renderEvents(filteredEvents = eventList) {
    const upcoming = filteredEvents.filter(eventItem => eventItem.checkAvailability());
    elements.eventCards.innerHTML = '';

    if (upcoming.length === 0) {
        elements.eventStatus.textContent = 'No eligible events match the current filters.';
        elements.eventStatus.style.display = 'block';
        return;
    }

    elements.eventStatus.style.display = 'none';

    const cards = upcoming.map(eventItem => {
        const card = document.createElement('article');
        card.className = 'event-card';

        const title = document.createElement('h4');
        title.textContent = eventItem.name;

        const when = document.createElement('p');
        when.textContent = `Date: ${eventItem.date}`;

        const details = document.createElement('p');
        details.textContent = `${eventItem.location} • ${eventItem.category}`;

        const seats = document.createElement('p');
        seats.textContent = `Seats left: ${eventItem.seats}`;

        const cost = document.createElement('p');
        cost.textContent = eventItem.price > 0 ? `Price: $${eventItem.price}` : 'Free entry';

        const description = document.createElement('p');
        description.textContent = eventItem.description;

        const image = document.createElement('img');
        image.src = eventItem.image;
        image.alt = eventItem.name;
        image.className = 'gallery-image';
        image.addEventListener('dblclick', () => {
            image.style.transform = image.style.transform === 'scale(1.4)' ? 'scale(1)' : 'scale(1.4)';
        });

        const registerButton = document.createElement('button');
        registerButton.textContent = 'Register';
        registerButton.className = 'register-button';
        registerButton.addEventListener('click', () => {
            registerUser(eventItem);
        });

        card.append(title, image, when, details, seats, cost, description, registerButton);
        return card;
    });

    cards.forEach(card => elements.eventCards.appendChild(card));

    if (window.jQuery) {
        $('#eventCards .event-card').hide().fadeIn(300);
    }
}

function updateFilterResults() {
    const category = elements.categoryFilter.value;
    const searchTerm = elements.searchInput.value.trim().toLowerCase();

    const filtered = eventList.filter(eventItem => {
        const categoryMatch = !category || eventItem.category === category;
        const searchMatch = !searchTerm || eventItem.name.toLowerCase().includes(searchTerm);
        return categoryMatch && searchMatch && eventItem.checkAvailability();
    });

    renderEvents(filtered);
}

function validatePhoneNumber(number) {
    const pattern = /^\d{3}-\d{3}-\d{4}$/;
    return pattern.test(number);
}

function showFormMessage(text, isError = false) {
    elements.eventStatus.textContent = text;
    elements.eventStatus.style.display = 'block';
    elements.eventStatus.style.color = isError ? '#b91c1c' : '#065f46';
}

function clearFormMessage() {
    elements.eventStatus.textContent = '';
    elements.eventStatus.style.display = 'none';
}

function registerUser(eventItem) {
    try {
        if (!eventItem.checkAvailability()) {
            throw new Error('This event is no longer available.');
        }

        const form = elements.registrationForm;
        const name = form.elements.name.value.trim();
        const email = form.elements.email.value.trim();
        const selectedEvent = form.elements.eventType.value;

        if (!name || !email || !selectedEvent) {
            throw new Error('Please complete your name, email, and event selection.');
        }
        const phoneValue = elements.phoneInput.value.trim();
        if (phoneValue && !validatePhoneNumber(phoneValue)) {
            throw new Error('Phone number must use the format 123-456-7890.');
        }

        let seatsLeft = eventItem.seats;
        seatsLeft--;
        eventItem.seats = seatsLeft;

        const categoryCounter = getRegistrationTracker(eventItem.category);
        const registrationCount = categoryCounter();

        elements.confirmationOutput.textContent = `Registered ${name} for ${eventItem.name}. Seats remaining: ${eventItem.seats}. Category registrations: ${registrationCount}.`;
        elements.confirmationOutput.style.display = 'block';

        localStorage.setItem('preferredEventType', selectedEvent);
        sessionStorage.setItem('preferredEventType', selectedEvent);
        elements.preferenceStatus.textContent = `Saved preferred event type: ${selectedEvent}.`;
        elements.preferenceStatus.style.display = 'block';

        sendRegistration({ name, email, event: eventItem.name, date: eventItem.date });
        renderEvents();
    } catch (error) {
        console.error('Registration error:', error);
        showFormMessage(error.message, true);
    }
}

function handleSubmit(event) {
    event.preventDefault();
    clearFormMessage();
    const selectedEventId = elements.eventType.value;
    const eventItem = eventList.find(item => item.id === selectedEventId);

    if (eventItem) {
        registerUser(eventItem);
    } else {
        showFormMessage('Please choose a valid event from the list.', true);
    }
}

async function sendRegistration(registrationData) {
    const payload = {
        ...registrationData,
        timestamp: new Date().toISOString()
    };

    showFormMessage('Sending registration to the server...');

    try {
        await new Promise(resolve => setTimeout(resolve, 700));
        const response = await fetch('https://jsonplaceholder.typicode.com/posts', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify(payload)
        });

        if (!response.ok) {
            throw new Error(`Server responded with status ${response.status}`);
        }

        const result = await response.json();
        showFormMessage(`Registration submitted successfully. Server ID: ${result.id}`);
    } catch (error) {
        console.error('Fetch error:', error);
        showFormMessage('Registration submission failed. Please try again later.', true);
    }
}

function listEventDetails(eventItem) {
    console.log('Event details:');
    Object.entries(eventItem).forEach(([key, value]) => {
        console.log(`${key}:`, value);
    });
}

function findNearbyEvents() {
    const geoResult = document.querySelector('#geoResult');

    if (!navigator.geolocation) {
        geoResult.textContent = 'Geolocation is not supported by your browser.';
        geoResult.style.display = 'block';
        return;
    }

    geoResult.textContent = 'Requesting your location...';
    geoResult.style.display = 'block';

    navigator.geolocation.getCurrentPosition(
        position => {
            geoResult.textContent = `Latitude: ${position.coords.latitude.toFixed(5)}, Longitude: ${position.coords.longitude.toFixed(5)}.`;
        },
        error => {
            if (error.code === error.PERMISSION_DENIED) {
                geoResult.textContent = 'Permission denied. Please allow location access to see nearby events.';
            } else if (error.code === error.TIMEOUT) {
                geoResult.textContent = 'Location request timed out. Try again.';
            } else {
                geoResult.textContent = 'Unable to determine your location right now.';
            }
        },
        { enableHighAccuracy: true, timeout: 10000, maximumAge: 0 }
    );
}

function fetchEventsMock() {
    return new Promise((resolve, reject) => {
        setTimeout(() => {
            const remoteEvents = [
                {
                    id: 'e5',
                    name: 'Community Coding Workshop',
                    date: '2026-10-03',
                    seats: 18,
                    category: 'art',
                    location: 'Library Hall',
                    price: 0,
                    description: 'Learn coding basics with volunteer instructors.',
                    image: 'https://via.placeholder.com/320x180?text=Coding+Workshop'
                }
            ];

            if (Array.isArray(remoteEvents)) {
                resolve(remoteEvents);
            } else {
                reject(new Error('Mock event data was malformed.'));
            }
        }, 1200);
    });
}

function loadMockEventsThen() {
    elements.eventStatus.textContent = 'Loading event data...';
    elements.eventStatus.style.display = 'block';

    fetchEventsMock()
        .then(remoteEvents => {
            remoteEvents.forEach(addEvent);
            renderEvents();
            elements.eventStatus.textContent = 'Event data loaded successfully.';
        })
        .catch(error => {
            console.error('Mock fetch error:', error);
            showFormMessage('Unable to load event data. Showing local events only.', true);
        });
}

async function loadMockEventsAsync() {
    try {
        const remoteEvents = await fetchEventsMock();
        remoteEvents.forEach(addEvent);
        renderEvents();
        elements.eventStatus.textContent = 'Mock events loaded with async/await.';
    } catch (error) {
        console.error('Async fetch error:', error);
        showFormMessage('Async event load failed.', true);
    }
}

function setupJQueryExample() {
    if (window.jQuery) {
        $('#registerBtn').click(() => {
            console.log('Register button clicked using jQuery');
        });

        $('#categoryFilter').change(() => {
            $('.event-card').fadeOut(100).fadeIn(200);
        });
    }
}

function initPortal() {
    defaultEvents.forEach(addEvent);

    elements.registrationForm.addEventListener('submit', handleSubmit);
    elements.categoryFilter.addEventListener('change', updateFilterResults);
    elements.searchInput.addEventListener('keydown', updateFilterResults);
    elements.findNearbyBtn.addEventListener('click', findNearbyEvents);
    elements.promoVideo.addEventListener('canplay', () => {
        document.querySelector('#videoStatus').textContent = 'Video ready to play.';
    });
    elements.clearPrefsBtn.addEventListener('click', () => {
        localStorage.clear();
        sessionStorage.clear();
        elements.preferenceStatus.textContent = 'Preferences cleared from storage.';
        elements.preferenceStatus.style.display = 'block';
    });
    elements.phoneInput.addEventListener('blur', () => {
        if (elements.phoneInput.value && !validatePhoneNumber(elements.phoneInput.value)) {
            showFormMessage('Phone number must use the format 123-456-7890.', true);
        } else {
            clearFormMessage();
        }
    });
    elements.messageInput.addEventListener('keydown', () => {
        elements.feedbackCount.textContent = `Feedback length: ${elements.messageInput.value.length} characters.`;
        elements.feedbackCount.style.display = 'block';
    });

    renderEvents();
    loadMockEventsThen();
    setupJQueryExample();

    const savedEventType = localStorage.getItem('preferredEventType');
    if (savedEventType) {
        elements.eventType.value = savedEventType;
        elements.preferenceStatus.textContent = `Loaded preferred event type from storage: ${savedEventType}.`;
        elements.preferenceStatus.style.display = 'block';
    }

    const musicEvents = eventList.filter(item => item.category === 'music');
    const musicLabels = musicEvents.map(({ name }) => `Workshop on ${name}`);
    console.log('Music events:', musicLabels);

    const clonedEvents = [...eventList];
    console.log('Cloned events list length:', clonedEvents.length);
    console.log('Example event object keys and values:');
    listEventDetails(clonedEvents[0]);
}

// Benefit of frameworks like React or Vue:
// They provide component-level state management, reusable UI components, and predictable updates when app data changes.
